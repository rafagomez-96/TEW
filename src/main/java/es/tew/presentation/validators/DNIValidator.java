package es.tew.presentation.validators;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("DNIValidator")
public class DNIValidator implements Validator<Object> {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return; // El atributo "required" se encargará de validar nulos
        }

        String dni = value.toString().trim().toUpperCase();

        // Verificar formato general
        if (!dni.matches("^[0-9]{8}[A-Z]$")) {
            throw new ValidatorException(
                new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                                 "Formato incorrecto", 
                                 "El DNI debe tener 8 números seguidos de una letra mayúscula.")
            );
        }

        // Verificar la letra del DNI
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        int numero = Integer.parseInt(dni.substring(0, 8));
        char letraCorrecta = letras.charAt(numero % 23);
        char letraDada = dni.charAt(8);

        if (letraCorrecta != letraDada) {
            throw new ValidatorException(
                new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                                 "Letra incorrecta", 
                                 "La letra del DNI no coincide con el número.")
            );
        }
    }
}
