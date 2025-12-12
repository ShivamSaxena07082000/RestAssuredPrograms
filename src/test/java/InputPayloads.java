public class InputPayloads {

    public static String getBookDetails(String name,String isbn,String author)
    {
        String payload = "{\n" +
                "    \"name\": \""+name+"\",\n" +
                "    \"isbn\": \""+isbn+"\",\n" +
                "    \"aisle\": \"223\",\n" +
                "    \"author\":\""+author+"\"\n" +
                "}";
        return payload;
    }

    public static String deletebookPayLoad(String ID)
    {
        String payload = "{\n" +
                "    \"ID\": \""+ID+"\"\n" +
                "}";
        return payload;
    }


}
