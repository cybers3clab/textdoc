package is.textdoc;

import is.textdoc.visitor.TextDocumentVisitor;

import java.util.Objects;

public final class TextDocument extends AbstractCompositeDocumentElement {
	private String title;
	
	@Override
	public String getText() {

		return getTitle();
	}
	@Override
	public void addChild(DocumentElement el) {

		if (Objects.requireNonNull(el) instanceof Section s) {
			super.addChild(s);

		}
		else	throw new IllegalArgumentException();

	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String string) {
		title = string;

	}
	
	//@Override
	public void accept(TextDocumentVisitor visitor) {
		visitor.visitTextDocument(this);

	}

	


}
