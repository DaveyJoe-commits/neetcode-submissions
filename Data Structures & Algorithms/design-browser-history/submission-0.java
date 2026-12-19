class UrlPage{
    String url;
    UrlPage prev;
    UrlPage next;

    public UrlPage(){

    }
    public UrlPage(String url){
        this.url = url;
        prev = null;
        next = null;
    }
    public UrlPage(String url, UrlPage prev){
        this.url = url;
        this.prev = prev;
        next = null;
    }
}

class BrowserHistory {
    UrlPage homepage;
    UrlPage currentPage;

    public BrowserHistory(String homepage) {
        this.homepage = new UrlPage(homepage);
        currentPage = this.homepage;
    }
    
    public void visit(String url) {
        currentPage.next = new UrlPage(url, currentPage);
        currentPage = currentPage.next;
    }
    
    public String back(int steps) {
        while(currentPage.prev!=null && steps>0){
            currentPage = currentPage.prev;
            steps--;
        }
        return currentPage.url;
    }
    
    public String forward(int steps) {
        while(currentPage.next!=null && steps>0){
            currentPage = currentPage.next;
            steps--;
        }
        return currentPage.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */