package um.library.r;

public enum FileExt {
	PDF,TIFF,EPS,PNG,JPEG;
	
	@Override
	public String toString(){
		return name().toLowerCase();
	}
}
