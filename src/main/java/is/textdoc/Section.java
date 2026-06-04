package is.textdoc;

import is.textdoc.visitor.TextDocumentVisitor;

import java.util.Objects;

public final class Section extends AbstractCompositeDocumentElement {
    private String title;

    public Section(String title) {
        this.title = title;
    }

    public Section() {
        this("");
    }

    @Override
    public String getText() {

        return getTitle();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String string) {
        title = string;
    }

    //@Override
    public void accept(TextDocumentVisitor visitor) {
        visitor.visitSection(this);
    }

    @Override
    public void addChild(DocumentElement el) {
        Objects.requireNonNull(el);
        switch (el) {
            case Paragraph par -> super.addChild(par);
            case SubSection sec -> super.addChild(sec);
            default -> {
                System.out.println(el.getClass());
                throw new IllegalArgumentException();
            }
        }

    }


}
