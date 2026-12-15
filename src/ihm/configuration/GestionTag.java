package src.ihm.configuration;

public interface GestionTag
{
	public void addTag( String type, String tag );


	public void setTag( String type, int idxTag, String tag );


	public void removeTag( String type, String tag );
}
