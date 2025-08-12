package com.cloe.courier.service.imp;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.service.MailService;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class MailServiceImp implements MailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private SpringTemplateEngine springTemplateEngine;

    /**
     * @param email
     * @param username
     * @param password
     * @return
     */
    @Override
    public BaseResponse sendPassword(String email, String username, String password, boolean isUpdate) {
        BaseResponse response = new BaseResponse();
        response.setTitle("ERROR");
        MimeMessage mmesage = javaMailSender.createMimeMessage();
        MimeMessageHelper mmesageHelper = new MimeMessageHelper(mmesage);
        Context context = new Context();
        Map<String, Object> props = new HashMap<>();
        props.put("username", username);
        props.put("password", password);
        props.put("url", "http://localhost:3224/graphiql?path=/graphql");
        props.put("title", !isUpdate ? "Le damos la bienvenida al" : "Le compartimos su nueva contraseña para el acceso a la plataforma.");
        props.put("strong", !isUpdate ? "\"Sistema para la gestión de guías\"." : "");

        context.setVariables(props);
        try {
            mmesageHelper.setFrom("Cloe Paqueterías <noresponder@oemoda.com>");
            mmesageHelper.setTo(email);
            mmesageHelper.setSubject(!isUpdate ? "¡Bienvenido!" : "¡Aviso importante!");
            mmesage.setHeader("X-Priority", "1");
            String template = springTemplateEngine.process("base_template.html", context);
            mmesageHelper.setText(template, true);
            javaMailSender.send(mmesage);
            response.setTitle("OK");
            response.setMessage("Las credenciales para el inicio de sesión fueron enviados exitosamente.");
        } catch (Exception e) {
            log.error("[MailServiceImp] sendPassword (Exception): {}", e.getMessage());
            response.setMessage(String.format("Ubo un error al tratar de enviar los datos de inicio de sesión, la contraseña generada es: %s, el mensaje de error: %s", password, e.getMessage()));
        }
        return response;
    }

    /**
     * Alias for {@link Component#value}.
     */
    @Override
    public String value() {
        return "";
    }

    /**
     * Returns the annotation interface of this annotation.
     *
     * @return the annotation interface of this annotation
     * @apiNote Implementation-dependent classes are used to provide
     * the implementations of annotations. Therefore, calling {@link
     * Object#getClass getClass} on an annotation will return an
     * implementation-dependent class. In contrast, this method will
     * reliably return the annotation interface of the annotation.
     * @see Enum#getDeclaringClass
     */
    @Override
    public Class<? extends Annotation> annotationType() {
        return null;
    }
}
