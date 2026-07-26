package car.example.bean;

public class MyBean {
    private String messesge;

    public void setMessesge(String messesge) {
        this.messesge = messesge;
    }

    public void showMassege(){
        System.out.println("Message :-"+messesge);
    }

    @Override
    public String toString() {
        return "MyBean{" +
                "messesge='" + messesge + '\'' +
                '}';
    }
}
