public class CustomString {
	private String text;

	public CustomString() {
		this.text = "";
	}

	public CustomString(String text) {
		setText(text);
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		if (text != null && !text.trim().isEmpty()) {
			this.text = text;
		} else {
			this.text = "";
		}
	}
}