package BrowserHistory;
public class Main {

    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.visit("github.com");

        browser.back();
        browser.back();

        browser.showCurrentPage();
    }
}