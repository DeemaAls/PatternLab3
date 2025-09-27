/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication18;

/**
 *
 * @author deemm
 */
// Prototype interface representing document templates
interface DocumentTemplate extends Cloneable {
    DocumentTemplate clone();
    void modify();
}

// Concrete implementation of the Prototype pattern for an Article Template
class ArticleTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new ArticleTemplate();
    }

    @Override
    public void modify() {
        System.out.println("Modifying Article Template...");
        // Additional modification logic for articles
    }
}

// Concrete implementation of the Prototype pattern for a Report Template
class ReportTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new ReportTemplate();
    }

    @Override
    public void modify() {
        System.out.println("Modifying Report Template...");
        // Additional modification logic for reports
    }
}

// Concrete implementation of the Prototype pattern for a Brochure Template
class BrochureTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new BrochureTemplate();
    }

    @Override
    public void modify() {
        System.out.println("Modifying Brochure Template...");
        // Additional modification logic for brochures
    }
}

// Client class for document generation
public class DocumentGenerationSystem {
    public static void main(String[] args) {
        // Creating and modifying document templates
        DocumentTemplate articleTemplate = new ArticleTemplate();
        DocumentTemplate reportTemplate = new ReportTemplate();
        DocumentTemplate brochureTemplate = new BrochureTemplate();

        // Cloning and modifying document templates for specific needs
        DocumentTemplate modifiedArticleTemplate = articleTemplate.clone();
        modifiedArticleTemplate.modify();

        DocumentTemplate modifiedReportTemplate = reportTemplate.clone();
        modifiedReportTemplate.modify();

        DocumentTemplate modifiedBrochureTemplate = brochureTemplate.clone();
        modifiedBrochureTemplate.modify();

        // Add more document templates and perform operations
    }
}
