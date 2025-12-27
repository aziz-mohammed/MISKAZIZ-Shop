package ENSAJ.service_notification.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;

import ENSAJ.service_commande.event.CommandeEtablieEvent;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final JavaMailSender javaMailSender;

    @KafkaListener(topics = "commande_etablie")
    public void listen(CommandeEtablieEvent commandeEtablieEvent) {

        log.info("Message reçu depuis le topic commande_etablie : {}", commandeEtablieEvent);

        MimeMessagePreparator messagePreparator = mimeMessage -> {
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage);
            messageHelper.setFrom("springshop@email.com");
            messageHelper.setTo(commandeEtablieEvent.getEmail());
            messageHelper.setSubject(
                    "Votre commande numéro " + commandeEtablieEvent.getNumCommande() + " est établie");
            messageHelper.setText(String.format(
                    "Bonjour %s %s,\n" +
                            "Votre commande avec le numéro %s a été établie avec succès.\n\n" +
                            "Cordialement",
                    commandeEtablieEvent.getPrenom(),
                    commandeEtablieEvent.getNom(),
                    commandeEtablieEvent.getNumCommande()));
        };

        try {
            javaMailSender.send(messagePreparator);
            log.info("Email envoyé avec succès");
        } catch (MailException e) {
            log.error("Erreur lors de l'envoi de l'email", e);
            throw new RuntimeException("Erreur lors de l'envoi de l'email", e);
        }
    }
}