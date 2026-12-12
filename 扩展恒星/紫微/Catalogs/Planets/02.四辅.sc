// Object HD 133002  ---  High Proper Motion Star  ---  OID=@344931   (@@5900,13)  ---  coobox=1701 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Star,Infra-Red Source,UV-emission Source,X-ray Source 
Star "HD 133002 A"
{
	DateUpdated     "2026-12-04"
	ParentBody      "TIC 288183829"
	Class           "G2V"
	AbsMagn         2.448
	MassSol         1.51
	RadSol          3.4
	LumBol          9.54
	Teff            5515
	FeH             -0.41
	Age             2.80

	BinaryOrbit     
	{
		Separation      80
	}
}

Star "HD 133002 B"
{
	DateUpdated     "2026-12-04"
	ParentBody      "TIC 288183829"
	Class           ""
	MassSol         0.15
}

// Object HD 113049  ---  Spectroscopic Binary  ---  OID=@408252   (@@5623,18)  ---  coobox=1766 
// Object types: Red Giant Branch star,Spectroscopic Binary,Near-IR Source (λ < 3 µm),Star,Star,Infra-Red Source,X-ray Source 
Star "HD 113049 A" // Gaia DR4
{
	DateUpdated     "2026-12-04"
	ParentBody      "TIC 198486253"
	Class           "K0III"
	AbsMagn         -0.019949239089917373 // +0.1125
	MassSol         2.775
	RadSol          14.25
	LumBol          108.85028481034415 // 计算的值
	Teff            4939
	FeH             0.088
	Age             0.53088444423098835220046186836775 // log(Age) = 8.725

	BinaryOrbit // Gaia DR4 OrbitalAlternative
	{
		PeriodDays      1975.746371829349
		//SemiMajorAxis   1.2831917600827514 // 8.487928535419375 mas (A)
		Eccentricity    0.1280127900319996
		Inclination     143.21219344465837
		AscendingNode   32.45176881439587
		Epoch           2458045.94938892144518 // 2017.5 + 109.67751215414518 d
		ArgOfPericenter 199.67138679600188
		MeanAnomaly     0
	}
}

Star "HD 113049 B"
{
	DateUpdated     "2026-12-04"
	ParentBody      "TIC 198486253"
	Class           "F2.9?"
}