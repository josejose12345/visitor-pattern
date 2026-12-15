# Document Exporter
El patrón **Visitor** está organizado así: un `Document` con elementos (`Heading`, `Paragraph`, `Image`, `BulletList`) que se exporta a HTML y a Markdown.

## Estructura

- `Document.java`: contenedor de elementos e interfaces `Element` y `Visitor`.
- `Heading`, `Paragraph`, `Image`, `BulletList`: elementos del documento.
- `HtmlExporter`, `MarkdownExporter`: visitantes que generan cada formato.
- `Main.java`: ejemplo de uso.

## Ejecutar

```bash
javac *.java
java Main
```
