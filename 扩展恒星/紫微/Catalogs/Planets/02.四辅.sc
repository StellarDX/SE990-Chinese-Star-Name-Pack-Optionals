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

	BinaryOrbit // 生成
	{
		RefPlane        "Equator"
		Period          11.7264008
		SemiMajorAxis   5.33162374
		Eccentricity    0.359369226
		Inclination     0.63023448
		AscendingNode   0
		ArgOfPericenter 180.739388
		MeanAnomaly     -146.289352
	}
}

Star "HD 113049 B"
{
	DateUpdated     "2026-12-04"
	ParentBody      "TIC 198486253"
	Class           "F2.9?"
}