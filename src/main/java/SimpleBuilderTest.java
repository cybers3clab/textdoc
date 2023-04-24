import is.textdoc.builder.DocumentBuilder;
import is.textdoc.builder.NativeBuilder;
import is.textdoc.html.HTMLTextBuilder;
import is.textdoc.json.JsonTextBuilder;
import is.textdoc.latex.LaTeXTextBuilder;
import is.textdoc.parser.TextDocumentParser;
import is.textdoc.txt.PlainTextBuilder;

import java.io.File;
import java.io.PrintWriter;

public class SimpleBuilderTest {

	public static void main(String[] args) throws Exception {
		if (args.length == 0) {
			System.out.println("No input file name given!");
			System.exit(1);
		}
		PrintWriter pw = new PrintWriter(System.out);
		//DocumentBuilder builder = new LaTeXTextBuilder(pw);
		//DocumentBuilder builder = new HTMLTextBuilder(pw);

		//DocumentBuilder builder = new JsonTextBuilder(pw);
		//DocumentBuilder builder = new PlainTextBuilder(pw);
		DocumentBuilder builder = new NativeBuilder(pw);

		TextDocumentParser tp = new TextDocumentParser(builder, new File(args[0]).toURI().toURL().toString());
		tp.build();

	}
}
