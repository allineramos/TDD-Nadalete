package ex2;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private int id;
    private String name;
    private int age;
    private List<Email> emails;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.emails = new ArrayList<>();
    }

    public void addEmail(Email email) {
        this.emails.add(email);
    }

    public List<String> isValidToInclude() {
        List<String> errors = new ArrayList<>();

        if (name == null) {
            errors.add("O nome deve ser composto por ao menos 2 partes e conter apenas letras");
        } else {
            String[] parts = name.trim().split("\\s+");
            if (parts.length < 2) {
                errors.add("O nome deve ser composto por ao menos 2 partes e conter apenas letras");
            } else {
                for (String part : parts) {
                    if (!part.matches("^[\\p{L}]+$")) {
                        errors.add("O nome deve ser composto por ao menos 2 partes e conter apenas letras");
                        break;
                    }
                }
            }
        }

        if (age < 1 || age > 200) {
            errors.add("A idade deve estar no intervalo [1, 200]");
        }

        if (emails == null || emails.isEmpty()) {
            errors.add("O objeto Person deve ter pelo menos um objeto da classe Email associado");
        } else {
            for (Email email : emails) {
                if (email.getName() == null || !email.getName().matches("^.+@.+\\..+$")) {
                    errors.add("O email deve estar no formato _____@____._____, sendo que cada parte deve ter ao menos um caractere");
                    break;
                }
            }
        }

        return errors;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public List<Email> getEmails() { return emails; }
}
