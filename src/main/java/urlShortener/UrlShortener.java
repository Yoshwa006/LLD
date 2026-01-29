package urlShortener;

public class UrlShortener {
    public static void main(String[] args) {
        Service service = new Service();
        System.out.println(service.put("yoshwaaasjvbsdbjjjvk.live"));
        System.out.println(service.get("shorturl0.com"));

        System.out.println(service.put("allwincsbbuicbvcb.com"));
        String allwinShortened = service.get("shorturl1.com");
        System.out.println(allwinShortened);
    }


}
