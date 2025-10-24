public class LogHolder {
    public String Log="";

    public void AddLog(String Sentence){
        if(this.Log==null){
            this.Log=Sentence;
        }else {
            this.Log+=" " + Sentence + "\n";
        }
    }

    public String getLog() {
        return Log;
    }

    public void setLog(String templog) {
    }
}