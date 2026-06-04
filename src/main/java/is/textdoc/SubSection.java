package is.textdoc;

import is.textdoc.visitor.TextDocumentVisitor;

import java.util.Objects;

public final class SubSection extends AbstractCompositeDocumentElement {
	private String title;

	public SubSection(String title) {
		this.title = title;
	}

	public SubSection() {
		this("");
	}

	@Override
	public String getText() {
		return getTitle();
	}

	@Override
	public void addChild(DocumentElement el) {
        if (Objects.requireNonNull(el) instanceof Paragraph p) {
            super.addChild(p);
        } else {
            throw new IllegalArgumentException();
        }

	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String string) {
		title = string;
	}

	//@Override
	public void accept(TextDocumentVisitor visitor) {
		visitor.visitSubSection(this);
	}
	
	
}
