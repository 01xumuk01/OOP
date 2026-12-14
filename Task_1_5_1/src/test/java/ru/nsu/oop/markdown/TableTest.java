package ru.nsu.oop.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import ru.nsu.oop.markdown.table.Table;
import ru.nsu.oop.markdown.text.Text;
import ru.nsu.oop.markdown.table.Table.Alignment;

class TableTest {

    @Test
    void exampleFromTask() {
        Table table = new Table.Builder()
                .withAlignments(Alignment.RIGHT, Alignment.LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .build();

        assertEquals("| Index | Random |\n"
                + "| ---: | :--- |\n"
                + "| 1 | **8** |\n"
                + "| 2 | 2 |", table.toString());
    }

    @Test
    void headerOnlyUsesLeftAlignmentForEachColumn() {
        Table table = new Table.Builder().addRow("A", "B").build();
        assertEquals("| A | B |\n| :--- | :--- |", table.toMarkdown());
    }

    @Test
    void escapesPipes() {
        Table table = new Table.Builder()
                .withAlignments(Alignment.CENTER)
                .addRow("A|B")
                .addRow(new Text.Bold("x|y"))
                .build();

        assertEquals("| A\\|B |\n| :---: |\n| **x\\|y** |", table.toMarkdown());
    }

    @Test
    void rejectsInvalidRows() {
        var builder = new Table.Builder();
        assertThrows(IllegalStateException.class, builder::build);
        assertThrows(IllegalArgumentException.class, () -> builder.addRow());
        builder.addRow("A", "B");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1));
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1, 2, 3));
    }

    @Test
    void checksAlignmentCountAndAllowsCorrection() {
        var builder = new Table.Builder().withAlignments(Alignment.RIGHT).addRow("A", "B");
        assertThrows(IllegalStateException.class, builder::build);
        builder.withAlignments(Alignment.LEFT, Alignment.CENTER);
        assertEquals("| A | B |\n| :--- | :---: |", builder.build().toMarkdown());
    }

    @Test
    void limitExcludesHeader() {
        var builder = new Table.Builder().withRowLimit(1).addRow("A").addRow(1);
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(2));
        assertEquals("| A |\n| :--- |\n| 1 |", builder.build().toMarkdown());
    }

    @Test
    void checksLimitAfterRowsWereAdded() {
        var builder = new Table.Builder().addRow("A").addRow(1).addRow(2);
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(0));
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(1));
        builder.withRowLimit(2);
        assertEquals("| A |\n| :--- |\n| 1 |\n| 2 |", builder.build().toMarkdown());
    }

    @Test
    void builderDoesNotChangeEarlierTable() {
        var builder = new Table.Builder().addRow("A");
        Table first = builder.build();
        Table second = builder.addRow(1).withAlignments(Alignment.RIGHT).build();
        assertEquals("| A |\n| :--- |", first.toMarkdown());
        assertEquals("| A |\n| ---: |\n| 1 |", second.toMarkdown());
    }

    @Test
    void equalityDependsOnRowsAndAlignments() {
        Table a = new Table.Builder().addRow("A").build();
        Table b = new Table.Builder().withAlignments(Alignment.LEFT).addRow("A").build();
        assertTrue(a.equals(a));
        assertNotEquals(a, "A");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        Table right = new Table.Builder().withAlignments(Alignment.RIGHT).addRow("A").build();
        assertNotEquals(a, right);
        assertNotEquals(a, new Table.Builder().addRow("B").build());
    }
}