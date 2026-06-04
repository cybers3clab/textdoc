package is.textdoc.visitor;

import is.textdoc.DocumentElement;
import is.textdoc.Paragraph;
import is.textdoc.Section;
import is.textdoc.SubSection;
import is.textdoc.TextDocument;

import java.util.Iterator;
import java.util.LinkedList;

public class RemoveSubSectionVisitor implements TextDocumentVisitor {
	private final LinkedList<DocumentElement> list = new LinkedList<>();

	@Override
	public void visitTextDocument(TextDocument d) {

		for (DocumentElement de : d) {
			de.accept(this);
		}
	}

	@Override
	public void visitSection(Section s) {
		assert list.isEmpty();
		// svuota la sezione corrente
		Iterator<DocumentElement> it = s.iterator();
		while (it.hasNext()) {
			DocumentElement de = it.next();
			de.accept(this);
			it.remove();
		}
		// ripopola la sezione
		it = list.iterator();
		while (it.hasNext()) {
			s.addChild(it.next());
			it.remove();
		}
		assert list.isEmpty();

	}

	@Override
	public void visitSubSection(SubSection sub) {
		list.add(new Paragraph("--"+sub.getText()+" --"));
		for (DocumentElement de : sub) {
			de.accept(this);
		}
	}

	@Override
	public void visitParagraph(Paragraph p) {
		list.add(p);
	}

}
