package is.textdoc;

import is.textdoc.visitor.TextDocumentVisitor;

public interface DocumentElement {
	String getText();

	default CompositeDocumentElement asComposite() {
		return null;
	}

	CompositeDocumentElement getParent();

	void accept(TextDocumentVisitor visitor);
}
