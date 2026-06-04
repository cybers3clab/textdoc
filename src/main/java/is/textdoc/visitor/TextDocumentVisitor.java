package is.textdoc.visitor;

import is.textdoc.Paragraph;
import is.textdoc.Section;
import is.textdoc.SubSection;
import is.textdoc.TextDocument;

public interface TextDocumentVisitor {
	void visitTextDocument(TextDocument d);

	void visitSection(Section s);

	void visitSubSection(SubSection sub);

	void visitParagraph(Paragraph p);
}
