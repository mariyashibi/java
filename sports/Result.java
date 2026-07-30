public class Result extends Student {
    Sports s = new Sports();

    public void getResultData() {
        getStudentData();
        s.getSportsData();
    }

    public void displayResult() {
        displayStudentData();
        s.displaySportsData();
        int total = mark1 + mark2 + mark3 + s.sportsScore;
        System.out.println("Total Score: " + total);
    }
}