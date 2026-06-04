import is.textdoc.TextDocument;
import is.textdoc.builder.TextDocumentBuilder;

import is.textdoc.html.HtmlTextVisitor;
import is.textdoc.parser.TextDocumentParser;

import is.textdoc.visitor.NativeTextVisitor;
import is.textdoc.visitor.RemoveSubSectionVisitor;
import is.textdoc.visitor.TextDocumentVisitor;

import java.io.File;
import java.io.PrintWriter;

public class RemoveSubsection {

	public static void main(String[] args) throws Exception {
		if (args.length == 0) {
			System.err.println("usage java RemoveSubsection inputFile");
			System.exit(1);
		}
		TextDocumentBuilder builder = new TextDocumentBuilder();

		File f = new File(args[0]);
		if (!f.isFile()) {
			System.err.println(args[0] + " not found!");
			System.exit(1);
		}
		TextDocumentParser tp = new TextDocumentParser(builder, new File(args[0]).toURI().toURL().toString());
		tp.build();
		TextDocument doc = builder.getDocument();

		TextDocumentVisitor visitor = new RemoveSubSectionVisitor();
		doc.accept(visitor);

		//visitor=new NativeTextVisitor(System.out);
visitor = new HtmlTextVisitor(System.out);
		doc.accept(visitor);


	}
}
