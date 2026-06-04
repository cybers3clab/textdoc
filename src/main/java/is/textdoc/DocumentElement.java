package is.textdoc;

import is.textdoc.visitor.TextDocumentVisitor;

public sealed interface DocumentElement permits CompositeDocumentElement, Paragraph {
	String getText();

	default CompositeDocumentElement asComposite() {
		return null;
	}


	void accept(TextDocumentVisitor visitor);
}
