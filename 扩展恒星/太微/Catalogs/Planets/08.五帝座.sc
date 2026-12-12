// Object HD 102590  ---  Double or Multiple Star  ---  OID=@1845209   (@@38317,11)  ---  coobox=13171 
// Object types: High Proper Motion Star,Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Variable Star,Star,UV-emission Source 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HD&number=102590
Barycenter "HD 102590 AB"
{
    ParentBody      "HD 102590"
	BinaryOrbit
	{
        Period          9944
		Separation      681.5515915670951 // 10.11 asec (Simbad)
        PositionAngle   76
	}
}

// Object HD 102590A  ---  High Proper Motion Star  ---  OID=@1845210   (@@38317,12)  ---  coobox=13171 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Star "GJ 447.1 A/GJ 9374 A/ADS 8311 A/BD+15 2381A/CCDM J11486+1417A/CSI+15 2381 2/IDS 11435+1450 A/WDS J11486+1417A/** BU 603A/TYC 870-989-1/Renson 29587/HD 102590A"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 48 38.709449
	Dec             14 17 3.14849
    AppMagn         5.99 // Stellarium
	ParentBody      "HD 102590 AB"
	Class           "A8V"
	AbsMagn         1.7962620962176519 // -0.05
	MassSol         1.2225
	RadSol          2.455
	LumBol          15.707618754616426 // 计算的值
	Teff            7334 // Gaia DR4
	FeH             -1.448
	Age             2.802205621666745 // log(Age) = 9.4475

	BinaryOrbit // VB6_Tok2023a BU_603AB Gr.3
	{
		Period          133.1232
		Separation      46.24573608918038 // 0.686 asec
		Eccentricity    0.788 // 2020: orbit of AB examined to study Mass sum. Eccentricity is poorly constrained
		Inclination     147.4
		AscendingNode   255.1
		Epoch           2429084.3296262613
		ArgOfPericenter 96.3
		MeanAnomaly     0
	}
}

// Object HD 102590B  ---  High Proper Motion Star  ---  OID=@1845211   (@@38317,13)  ---  coobox=13171 
// Object types: High Proper Motion Star,Double or Multiple Star,Star 
Star "GJ 447.1 B/GJ 9374 B/ADS 8311 B/BD+15 2381B/CCDM J11486+1417B/CSI+15 2381 3/IDS 11435+1450 B/WDS J11486+1417B/** BU 603B/HD 102590B/TYC 870-989-2"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 48 38.683897
	Dec             14 17 4.24776
	ParentBody      "HD 102590 AB"
	Class           "G2V"
	MassSol         1.09
}

// Object Gaia DR3 3923191426460144896  ---  High Proper Motion Star  ---  OID=@27233412   (@@-1,255)  ---  coobox=13171 
// Object types: High Proper Motion Star,Star 
Star "Gaia DR3 3923191426460144896"
{
	DateUpdated     "2026-12-12"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              11 48 39.3879984315
	Dec             14 17 5.44126534
	Parallax        14.4764
    ParentBody      "HD 102590"
	Class           ""
	// Measures     
	//AbsMagn          // +0.0025
	MassSol         0.223
	RadSol          0.241
	LumBol          0.005177553289322799 // 计算的值
	Teff            3154 // Gaia DR4
	FeH             -0.172
	Age             3.5481338923357604 // log(Age) = 9.55
}
