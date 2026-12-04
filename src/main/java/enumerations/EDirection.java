package enumerations;

public enum EDirection {

	NORTH("N", 0, 1),
	NORTH_EAST("NE", 1, 1),
	EAST("E", 1, 0),
	SOUTH_EAST("SE", 1, -1),
	SOUTH("S", 0, -1),
	SOUTH_WEST("SW", -1, -1),
	WEST("W", -1, 0),
	NORTH_WEST("NW", -1, 1);

	private final String code;
	private final int dx;
	private final int dy;

	EDirection(String code, int dx, int dy) {
		this.code = code;
		this.dx = dx;
		this.dy = dy;
	}

	protected String getCode() {
		return code;
	}

	public int getDx() {
		return dx;
	}

	public int getDy() {
		return dy;
	}

	public EDirection tournerDroite() {
		return values()[(ordinal() + 1) % values().length];
	}

	public EDirection tournerGauche() {
		return values()[
				(ordinal() - 1 + values().length) % values().length
				];
	}
}