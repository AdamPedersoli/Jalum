package src.metier;

public enum Portee
{
		CLASSE("classe"),
		INSTANCE("instance");

	private final String portee;

	private Portee(String portee)
	{
		this.portee = portee;
	}


	public String getPortee()
	{
		return this.portee;
	}


	public static Portee getConstante( String nom )
	{
		for ( Portee portee : values() )
		{
			if ( portee.getPortee().equals( nom ) )
				return portee;
		}

		return null;
	}
}
