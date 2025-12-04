import java.util.LinkedList;
import java.util.Queue;

class Article {
    private String content;
    private boolean isEdited;

    public Article(String content) {
        this.content = content;
        this.isEdited = false;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isEdited() {
        return isEdited;
    }

    public void setEdited(boolean edited) {
        isEdited = edited;
    }
}

class PrintQueue {
    private Queue<Article> queue = new LinkedList<>();
    private int totalArticles;
    private int finishedArticles;

    public PrintQueue(int totalArticles) {
        this.totalArticles = totalArticles;
        this.finishedArticles = 0;
    }

    public synchronized void addArticle(Article article) {
        queue.add(article);
        notifyAll();
    }

    public synchronized Article getArticleForEditing() {
        while (queue.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return queue.poll();
    }

    public synchronized void articleFinished() {
        finishedArticles++;
        notifyAll();
    }

    public synchronized boolean allArticlesEdited() {
        return finishedArticles == totalArticles;
    }
}

class Writer extends Thread {
    private PrintQueue queue;
    private String name;
    private static int articleCount = 1;

    public Writer(String name, PrintQueue queue) {
        this.name = name;
        this.queue = queue;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(200); // Simulate writing
                Article article = new Article("Article " + articleCount++ + " by " + name);
                System.out.println(name + " wrote: " + article.getContent());
                queue.addArticle(article);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class Editor extends Thread {
    private PrintQueue queue;
    private String name;

    public Editor(String name, PrintQueue queue) {
        this.name = name;
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            Article article = queue.getArticleForEditing();
            if (article == null)
                break;

            try {
                Thread.sleep(300); // Simulate editing
                article.setContent(article.getContent() + " (Edited by " + name + ")");
                article.setEdited(true);
                System.out.println(name + " edited: " + article.getContent());
                queue.articleFinished();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class PublishingManager extends Thread {
    private PrintQueue queue;
    private Editor[] editors;

    public PublishingManager(PrintQueue queue, Editor[] editors) {
        this.queue = queue;
        this.editors = editors;
    }

    @Override
    public void run() {
        // Wait for all editors to finish
        while (true) {
            boolean editorsAlive = false;
            for (Editor editor : editors) {
                if (editor.isAlive()) {
                    editorsAlive = true;
                    break;
                }
            }
            if (!editorsAlive && queue.allArticlesEdited()) {
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Publish articles
        System.out.println("\nPublishing Manager: Starting publication of all articles");
        for (int i = 1; i <= 9; i++) { // Total articles = 3 writers * 3 articles
            try {
                Thread.sleep(100); // Simulate publishing
                System.out.println("Published: Article " + i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Publishing Manager: All articles published");
    }
}

public class ArticleProcessingSystem {
    public static void main(String[] args) {
        PrintQueue queue = new PrintQueue(9); // 3 writers * 3 articles = 9 total

        // Create writer threads
        Writer[] writers = new Writer[3];
        for (int i = 0; i < 3; i++) {
            writers[i] = new Writer("Writer-" + (i + 1), queue);
        }

        // Create editor threads
        Editor[] editors = new Editor[2];
        for (int i = 0; i < 2; i++) {
            editors[i] = new Editor("Editor-" + (i + 1), queue);
        }

        // Create publishing manager
        PublishingManager publisher = new PublishingManager(queue, editors);

        // Start all threads
        for (Writer writer : writers) {
            writer.start();
        }
        for (Editor editor : editors) {
            editor.start();
        }
        publisher.start();

        // Wait for writers to finish
        for (Writer writer : writers) {
            try {
                writer.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Signal editors to stop by adding null articles
        for (int i = 0; i < editors.length; i++) {
            queue.addArticle(null);
        }

        // Wait for publisher to finish
        try {
            publisher.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}