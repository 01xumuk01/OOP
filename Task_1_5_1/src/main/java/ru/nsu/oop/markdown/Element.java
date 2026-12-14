package ru.nsu.oop.markdown;

/** Базовый класс элементов Markdown. */
public abstract class Element {

    /** Создаёт базовую часть элемента Markdown. */
    protected Element() {
    }

    /**
     * Возвращает разметку элемента.
     *
     * @return строка в формате Markdown
     */
    public abstract String toMarkdown();

    /**
     * Возвращает результат {@link #toMarkdown()}.
     *
     * @return разметка элемента
     */
    @Override
    public String toString() {
        return toMarkdown();
    }
}