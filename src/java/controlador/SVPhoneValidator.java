package controlador;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

@FacesValidator("svPhoneValidator")
public class SVPhoneValidator implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String phone = value.toString();

        if (!phone.matches("^[2367]\\d{3}-\\d{4}$")) {
            throw new ValidatorException(
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Validation",
                    "Invalid phone format. Use ####-#### and start with 2, 3, 6 or 7.")
            );
        }
    }
}