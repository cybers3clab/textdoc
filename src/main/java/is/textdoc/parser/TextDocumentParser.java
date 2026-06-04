package is.textdoc.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.StringTokenizer;

import is.textdoc.builder.DocumentBuilder;

public class TextDocumentParser {

	private final String urlstring;




	private StringTokenizer st;
	private int lineNr = 0;

	private final DocumentBuilder builder;

	private String token;

	public TextDocumentParser(DocumentBuilder builder, String urlstring) {
		this.builder = builder;
		this.urlstring = urlstring;
	}

	public void build() {

		try {
			doParse();
		} catch (TextParseException e) {

			e.printStackTrace();

		}

	}

	private String nextToken(BufferedReader br) throws IOException {
		while (st == null || !st.hasMoreTokens()) {

			String line =  br.readLine();
				lineNr++;

			if (line == null)
				return null;

			st = new StringTokenizer(line);
		}


		return st.nextToken();

	}

	private void doParse() throws TextParseException {

		URL url;
		try {
			url = new URI(urlstring).toURL();
		} catch (MalformedURLException | URISyntaxException e) {
			throw new RuntimeException("Input document unreachable "+e);
		}

        try (BufferedReader br =new BufferedReader(new InputStreamReader(url.openStream()))){

				readDocument(br);

		} catch (IOException e) {
				e.printStackTrace();
				throw new TextParseException("Errore di lettura");

		}


	}

	private void readDocument(BufferedReader br) throws TextParseException,IOException {
		token = nextToken(br);
		if (token == null)
			throw new TextParseException("Atteso token");
		if (!token.equals("<Document>"))
			throw new TextParseException("line " + lineNr
					+ " Atteso: <Document> trovato:" + token);

		String tit = readText(br);
		builder.openDocument(tit);


		if (token == null)
			throw new TextParseException("Atteso token");
		while (!token.equals("</Document>")) {

			if (!token.equals("<Section>"))
				throw new TextParseException("line " + lineNr
						+ " Atteso: <Section> trovato:" + token);
			readSection(br);
			token = nextToken(br);
			if (token == null)
				throw new TextParseException("Atteso token");
		}
		builder.closeDocument();
	}

	private void readSection(BufferedReader br) throws TextParseException,IOException {

		String tit = readText(br);
		builder.openSection(tit);

		if (token == null)
			throw new TextParseException("Atteso token");
		while (!token.equals("</Section>")) {

			if (token.equals("<SubSection>"))
				readSubsection(br);
			else if (token.equals("<Paragraph>"))
				readParagraph(br);
			else
				throw new TextParseException("line " + lineNr
						+ " Atteso: <SubSection> o <Paragraph> trovato:"
						+ token);
			token = nextToken(br);
			if (token == null)
				throw new TextParseException("Atteso token");
		}
		builder.closeSection();
	}

	public String readText(BufferedReader br) throws TextParseException,IOException {
		StringBuilder par = new StringBuilder();
		token = nextToken(br);
		if (token == null)
			throw new TextParseException("line " + lineNr + " Atteso token");
		while (token.charAt(0) != '<') {


			par.append(" ").append(token);
			//par += " " + token;
			token = nextToken(br);
			if (token == null)
				throw new TextParseException("line " + lineNr + " Atteso token");
		}
		return par.toString();
	}

	private void readParagraph(BufferedReader br) throws TextParseException,IOException {
		StringBuilder par = new StringBuilder();
		token = nextToken(br);
		if (token == null)
			throw new TextParseException("line " + lineNr + " Atteso token");
		while (!token.equals("</Paragraph>")) {


			par.append(" ").append(token);
			token = nextToken(br);
			if (token == null)
				throw new TextParseException("line " + lineNr + " Atteso token");
		}

		builder.addParagraph(par.toString());
	}

	private void readSubsection(BufferedReader br) throws TextParseException,IOException {
		String tit = readText(br);
		builder.openSubsection(tit);

		if (token == null)
			throw new TextParseException("line " + lineNr + " Atteso token");
		while (!token.equals("</SubSection>")) {

			if (token.equals("<Paragraph>"))
				readParagraph(br);
			else
				throw new TextParseException("line " + lineNr
						+ " Atteso: <Paragraph> trovato:" + token);
			token = nextToken(br);
			if (token == null)
				throw new TextParseException("Atteso token");
		}
		builder.closeSubsection();
	}

}