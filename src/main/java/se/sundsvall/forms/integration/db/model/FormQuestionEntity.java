package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "FORM_QUESTION")
public class FormQuestionEntity {

    @Id
    @UuidGenerator
    @Column(name = "form_id")
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int position;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String label;

    @Column(name = "help_text")
    private String helpText;

    @Column
    private String placeholder;

    @Column
    private String widget;

    @Column
    private String options;

    @Column
    private boolean required;

    @Column(name = "show_if_question_id")
    private UUID showIfQuestionId;

    @Column(name = "show_if_value")
    private String showIfValue;

    protected FormQuestionEntity(){}

    public FormQuestionEntity(String name, int position, String type,
                              String label, String helpText, String placeholder,
                              String widget, String options, boolean required,
                              UUID showIfQuestionId, String showIfValue) {
        this.name = name;
        this.position = position;
        this.type = type;
        this.label = label;
        this.helpText = helpText;
        this.placeholder = placeholder;
        this.widget = widget;
        this.options = options;
        this.required = required;
        this.showIfQuestionId = showIfQuestionId;
        this.showIfValue = showIfValue;
    }
}
