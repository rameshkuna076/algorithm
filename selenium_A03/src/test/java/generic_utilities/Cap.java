package generic_utilities;



public class Cap {
	
	    public static void main(String[] args) {
	        String text = "hi my name is luffy";
	        String result = capitalizeWords(text);
	        
	        System.out.println(result);
	        
	    }

	    public static String capitalizeWords(String str) {
	        if (str == null || str.isEmpty()) {
	            return str;
	        }

	        StringBuilder capitalized = new StringBuilder();
	        boolean capitalizeNext = true;

	        for (char c : str.toCharArray()) {
	            if (Character.isWhitespace(c)) {
	                capitalizeNext = true;
	                capitalized.append(c);
	            } else if (capitalizeNext) {
	                capitalized.append(Character.toTitleCase(c));
	                capitalizeNext = false;
	            } else {
	                capitalized.append(c);
	            }
	        }

	        return capitalized.toString();
	    }
	}



