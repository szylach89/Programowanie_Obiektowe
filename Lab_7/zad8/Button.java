package zad8;

public class Button {
    ClickListener listener;
    ClickListener setClickListener() {
        return new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("Kliknięto");
            }
        };
    }

    void click() {
        listener.onClick();
    }
}
