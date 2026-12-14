package ru.nsu.oop.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import org.junit.jupiter.api.Test;
import ru.nsu.oop.markdown.text.Text;
import ru.nsu.oop.markdown.uniqueentities.CodeBlock;
import ru.nsu.oop.markdown.uniqueentities.Heading;
import ru.nsu.oop.markdown.uniqueentities.Image;
import ru.nsu.oop.markdown.uniqueentities.Link;
import ru.nsu.oop.markdown.uniqueentities.MarkdownList;
import ru.nsu.oop.markdown.uniqueentities.Quote;
import ru.nsu.oop.markdown.uniqueentities.Task;

class ElementTest {

    @Test
    void plainText() {
        checkText(Text::new, "Java");
        assertEquals("", new Text("").toMarkdown());
    }

    @Test
    void bold() {
        checkText(Text.Bold::new, "**Java**");
        assertNotEquals(new Text.Bold("Java"), new Text("Java"));
    }

    @Test
    void italic() {
        checkText(Text.Italic::new, "*Java*");
    }

    @Test
    void strikethrough() {
        checkText(Text.Strikethrough::new, "~~Java~~");
    }

    @Test
    void inlineCode() {
        checkText(Text.InlineCode::new, "`Java`");
    }

    @Test
    void headingJoinsPartsAndCopiesList() {
        List<Element> parts = new ArrayList<>();
        parts.add(new Text("Тема: "));
        parts.add(new Text.Bold("Java"));
        Heading heading = new Heading(parts, 2);
        parts.clear();

        var copy = new Heading(List.of(new Text("Тема: "), new Text.Bold("Java")), 2);
        check(heading, copy, "## Тема: **Java**");
        assertNotEquals(heading, new Heading(List.of(new Text("Другое")), 2));
    }

    @Test
    void headingLevels() {
        var parts = List.of(new Text("А"));
        assertEquals("# А", new Heading(parts, 1).toMarkdown());
        assertEquals("###### А", new Heading(parts, 6).toMarkdown());
        assertNotEquals(new Heading(parts, 1), new Heading(parts, 6));
        assertThrows(IllegalArgumentException.class, () -> new Heading(parts, 0));
        assertThrows(IllegalArgumentException.class, () -> new Heading(parts, 7));
    }

    @Test
    void link() {
        var parts = List.of(new Text.Bold("Сайт"));
        var link = new Link(parts, "/a");
        check(link, new Link(parts, "/a"), "[**Сайт**](/a)");
        assertNotEquals(link, new Link(parts, "/b"));
        assertNotEquals(link, new Link(List.of(new Text("Сайт")), "/a"));
    }

    @Test
    void image() {
        var image = new Image("Кот", "a.png");
        check(image, new Image("Кот", "a.png"), "![Кот](a.png)");
        assertNotEquals(image, new Image("Пёс", "a.png"));
        assertNotEquals(image, new Image("Кот", "b.png"));
    }

    @Test
    void codeBlock() {
        var block = new CodeBlock("a\nb", "java");
        check(block, new CodeBlock("a\nb", "java"), "```java\na\nb\n```");
        assertNotEquals(block, new CodeBlock("a", "java"));
        assertNotEquals(block, new CodeBlock("a\nb", ""));
        assertEquals("```\nx\n```", new CodeBlock("x", "").toMarkdown());
    }

    @Test
    void task() {
        var parts = List.of(new Text("Сдать "), new Text.Bold("ООП"));
        var done = new Task(parts, true);
        var todo = new Task(parts, false);
        check(done, new Task(parts, true), "- [x] Сдать **ООП**");
        assertEquals("- [ ] Сдать **ООП**", todo.toMarkdown());
        assertNotEquals(done, todo);
        assertNotEquals(done, new Task(List.of(new Text("Другое")), true));
    }

    @Test
    void listIndentsContinuationLines() {
        var items = List.of(new Text("A\nB"), new Text("C"));
        var list = new MarkdownList(items, true);
        var bullets = new MarkdownList(items, false);
        check(list, new MarkdownList(items, true), "1. A\n   B\n2. C");
        assertEquals("- A\n  B\n- C", bullets.toMarkdown());
        assertNotEquals(list, bullets);
        assertNotEquals(list, new MarkdownList(List.of(new Text("A")), true));
    }

    @Test
    void quotePrefixesEveryLine() {
        var items = List.of(new Text("A"), new Text("B"));
        var parts = List.of(new Text("Языки"), new MarkdownList(items, false));
        var quote = new Quote(parts);
        check(quote, new Quote(parts), "> Языки\n> - A\n> - B");
        assertNotEquals(quote, new Quote(items));
    }

    private static void checkText(Function<String, Element> factory, String expected) {
        Element text = factory.apply("Java");
        check(text, factory.apply(new String("Java")), expected);
        assertNotEquals(text, factory.apply("Python"));
    }

    private static void check(Element a, Element b, String expected) {
        assertEquals(expected, a.toMarkdown());
        assertEquals(expected, a.toString());
        assertTrue(a.equals(a));
        assertFalse(a.equals(null));
        assertNotEquals(a, expected);
        assertEquals(a, b);
        assertEquals(b, a);
        assertEquals(a.hashCode(), b.hashCode());
    }
}