package controlador;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import modelo.Author;
import modelo.AuthorModel;
import modelo.LiteraryGenre;
import modelo.LiteraryGenreModel;

@ManagedBean(name = "authorBean")
@ViewScoped
public class AuthorBean implements Serializable {

    private Author author = new Author();
    private AuthorModel authorModel = new AuthorModel();
    private LiteraryGenreModel genreModel = new LiteraryGenreModel();

    private List<Author> authorList = new ArrayList<Author>();
    private List<LiteraryGenre> genreList = new ArrayList<LiteraryGenre>();

    private int selectedGenreFilter;
    private String filterText = "";
    private boolean editing = false;
    
    // VARIABLE AGREGADA POR HENRY: Guarda el texto dinámico para la alerta en pantalla
    private String mensajeAlerta = "";

    @PostConstruct
    public void init() {
        loadAuthors();
        loadGenres();
    }

    public void loadAuthors() {
        authorList = authorModel.listAuthors();
    }

    public void loadGenres() {
        genreList = genreModel.listGenres();
    }

    public void save() {
        try {
            // LÓGICA DE CONTROL (Aporte Henry): Compara contra la lista en memoria
            boolean autorRepetido = false;
            if (this.authorList != null) {
                for (Author a : this.authorList) {
                    if (a.getAuthorName().trim().equalsIgnoreCase(this.author.getAuthorName().trim())) {
                        autorRepetido = true;
                        break;
                    }
                }
            }

            // Si ya existe, inyectamos el texto directo que leerá el cuadro de Validaciones
            if (autorRepetido) {
                this.mensajeAlerta = "Aviso: El autor '" + this.author.getAuthorName() + "' ya fue agregado anteriormente.";
            } else {
                this.mensajeAlerta = ""; // Limpio si es un autor totalmente nuevo
            }

            // Se ejecuta el insert de todas formas porque la guía dice que NO debe impedir el guardado
            authorModel.insertAuthor(author);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Success",
                            "Author saved successfully."));

            author = new Author();
            editing = false;
            loadAuthors();

        } catch (Exception e) {
            this.mensajeAlerta = "Error: " + e.getMessage();
        }
    }

    public void prepareEdit() {
        editing = true;
    }

    public void selectAuthor(Author selected) {
        author = selected;
        editing = true;
    }

    public void update() {
        try {
            authorModel.updateAuthor(author);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Success",
                            "Author updated successfully."));

            author = new Author();
            editing = false;
            loadAuthors();

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error",
                            e.getMessage()));
        }
    }

    public void delete(int idAuthor) {
        try {
            authorModel.deleteAuthor(idAuthor);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Success",
                            "Author deleted successfully."));

            loadAuthors();

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error",
                            e.getMessage()));
        }
    }

    public void filterByGenre() {
        if (selectedGenreFilter == 0) {
            loadAuthors();
        } else {
            authorList = authorModel.listAuthorsByGenre(selectedGenreFilter);
        }
    }

    public List<Author> getFilteredAuthorList() {
        if (filterText == null || filterText.trim().isEmpty()) {
            return authorList;
        }

        List<Author> filtered = new ArrayList<Author>();
        String text = filterText.toLowerCase();

        for (Author a : authorList) {
            if (a.getAuthorName().toLowerCase().contains(text)
                    || a.getPhone().toLowerCase().contains(text)
                    || a.getBirthDate().toLowerCase().contains(text)
                    || a.getGenreName().toLowerCase().contains(text)) {
                filtered.add(a);
            }
        }

        return filtered;
    }

    public int countVisibleAuthors() {
        return getFilteredAuthorList().size();
    }

    public void clearForm() {
        author = new Author();
        editing = false;
    }

    // =========================================================================
    // GETTERS Y SETTERS
    // =========================================================================
    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Author> getAuthorList() {
        return authorList;
    }

    public void setAuthorList(List<Author> authorList) {
        this.authorList = authorList;
    }

    public List<LiteraryGenre> getGenreList() {
        return genreList;
    }

    public void setGenreList(List<LiteraryGenre> genreList) {
        this.genreList = genreList;
    }

    public int getSelectedGenreFilter() {
        return selectedGenreFilter;
    }

    public void setSelectedGenreFilter(int selectedGenreFilter) {
        this.selectedGenreFilter = selectedGenreFilter;
    }

    public String getFilterText() {
        return filterText;
    }

    public void setFilterText(String filterText) {
        this.filterText = filterText;
    }

    public boolean isEditing() {
        return editing;
    }

    public void setEditing(boolean editing) {
        this.editing = editing;
    }

    // MÉTODOS AGREGADOS POR HENRY: Conexión directa con la alerta visual
    public String getMensajeAlerta() {
        return mensajeAlerta;
    }

    public void setMensajeAlerta(String mensajeAlerta) {
        this.mensajeAlerta = mensajeAlerta;
    }
}