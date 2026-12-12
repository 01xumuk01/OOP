package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/** Пункт списка задач с отметкой о выполнении. */
public final class Task extends Element {

    private final List<Element> parts;
    private final boolean completed;

    /**
     * Создаёт задачу.
     *
     * @param parts фрагменты описания задачи
     * @param completed {@code true}, если задача выполнена
     */
    public Task(List<? extends Element> parts, boolean completed) {
        this.parts = List.copyOf(parts);
        this.completed = completed;
    }

    @Override
    public String toMarkdown() {
        String body = parts.stream()
                .map(Element::toMarkdown)
                .collect(Collectors.joining());

        return (completed ? "- [x] " : "- [ ] ") + body;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Task other)) {
            return false;
        }

        return completed == other.completed && parts.equals(other.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(completed, parts);
    }

}
