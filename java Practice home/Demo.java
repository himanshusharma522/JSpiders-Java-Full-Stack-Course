class Demo {

    // method to add two byte numbers
    public static byte add(byte n1, byte n2) {
        int sum = n1 + n2;   // result is int
        System.out.println(sum);
        return (byte) sum;   // type cast required
    }
	public static short add(short n1 , short n2){
	int sum = n1 + n2;
	System.out.println(sum);
	return (short) sum;
	}
    public static void main(String[] args) {
        add((byte)10, (byte)25);     }
	add((short)20,(short)20));
}
