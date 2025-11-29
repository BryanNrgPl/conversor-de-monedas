import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConversionMenu{

    Scanner scanner = new Scanner(System.in);

    boolean running = true;

    public void start(){
        System.out.println("Bienvenido al Conversor de monedas!");

        HttpClient cliente = HttpClient.newHttpClient();



        while(running){

            opciones();

            String input = scanner.nextLine().trim().toUpperCase();

            switch (input) {
                case "1" -> running = false;
                case "2" -> codigoMonedas();
                case "0" -> {
                    System.out.println("Origen: ");
                    String monedaOrigen = scanner.nextLine();

                    System.out.println("Destino: ");
                    String monedaDestino = scanner.nextLine();

                    // Verificar que el monto sea valido
                    boolean isValid = false;

                    while (!isValid){
                        System.out.println("Monto: ");

                        try{
                            double monto = Double.parseDouble(scanner.nextLine());
                            isValid = true;
                        }catch (NumberFormatException e){
                            System.out.println("Escribe un número valido");
                        }

                    }


                }
                default -> {
                    URI url = URI.create("https://v6.exchangerate-api.com/v6/9dd153198bf8838194a58ec0/latest/" + input);
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(url)
                            .GET()
                            .build();

                    try {
                        HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
                        System.out.println(response);
                    } catch (Exception e) {
                        System.out.println("Ha ocurrido un error: " + e.getMessage());
                    }
                }
            }


        }
        System.out.println("El programa finalizó");

    }

    public void opciones(){
        System.out.println("0) Conversion");
        System.out.println("1) Salir");
        System.out.println("2) Códigos de monedas");
    }

    public void codigoMonedas(){
        String monedas = """
                Dólar estadounidense = USD
                Dirham de Emiratos Árabes Unidos = AED
                Afgani afgano = AFN
                Lek albanés = ALL
                Dram armenio = AMD
                Florín antillano neerlandés = ANG
                Kwanza angoleño = AOA
                Peso argentino = ARS
                Dólar australiano = AUD
                Florín de Aruba = AWG
                Manat azerbaiyano = AZN
                Marco bosnioherzegovino = BAM
                Dólar de Barbados = BBD
                Taka de Bangladés = BDT
                Lev búlgaro = BGN
                Dinar bahreiní = BHD
                Franco burundés = BIF
                Dólar bermudeño = BMD
                Dólar de Brunéi = BND
                Boliviano = BOB
                Real brasileño = BRL
                Dólar bahameño = BSD
                Ngultrum butanés = BTN
                Pula de Botsuana = BWP
                Rublo bielorruso = BYN
                Dólar beliceño = BZD
                Dólar canadiense = CAD
                Franco congoleño = CDF
                Franco suizo = CHF
                Unidad de fomento chilena = CLF
                Peso chileno = CLP
                Yuan chino offshore = CNH
                Yuan chino = CNY
                Peso colombiano = COP
                Colón costarricense = CRC
                Peso cubano = CUP
                Escudo caboverdiano = CVE
                Corona checa = CZK
                Franco yibutiano = DJF
                Corona danesa = DKK
                Peso dominicano = DOP
                Dinar argelino = DZD
                Libra egipcia = EGP
                Nakfa eritreo = ERN
                Birr etíope = ETB
                Euro = EUR
                Dólar fiyiano = FJD
                Libra malvinense = FKP
                Corona feroesa = FOK
                Libra esterlina = GBP
                Lari georgiano = GEL
                Libra de Guernsey = GGP
                Cedi ghanés = GHS
                Libra de Gibraltar = GIP
                Dalasi gambiano = GMD
                Franco guineano = GNF
                Quetzal guatemalteco = GTQ
                Dólar guyanés = GYD
                Dólar hongkonés = HKD
                Lempira hondureño = HNL
                Kuna croata (legacy) = HRK
                Gourde haitiano = HTG
                Forinto húngaro = HUF
                Rupia indonesia = IDR
                Nuevo séquel israelí = ILS
                Libra de Isla de Man = IMP
                Rupia india = INR
                Dinar iraquí = IQD
                Rial iraní = IRR
                Corona islandesa = ISK
                Libra de Jersey = JEP
                Dólar jamaiquino = JMD
                Dinar jordano = JOD
                Yen japonés = JPY
                Chelín keniano = KES
                Som kirguís = KGS
                Riel camboyano = KHR
                Dólar de Kiribati = KID
                Franco comorense = KMF
                Won surcoreano = KRW
                Dinar kuwaití = KWD
                Dólar caimano = KYD
                Tenge kazajo = KZT
                Kip laosiano = LAK
                Libra libanesa = LBP
                Rupia de Sri Lanka = LKR
                Dólar liberiano = LRD
                Loti lesothense = LSL
                Dinar libio = LYD
                Dírham marroquí = MAD
                Leu moldavo = MDL
                Ariary malgache = MGA
                Dinar macedonio = MKD
                Kyat birmano = MMK
                Tugrik mongol = MNT
                Pataca macaense = MOP
                Ouguiya mauritano = MRU
                Rupia mauricia = MUR
                Rufiyaa maldiva = MVR
                Kwacha malauí = MWK
                Peso mexicano = MXN
                Ringgit malayo = MYR
                Metical mozambiqueño = MZN
                Dólar namibio = NAD
                Naira nigeriana = NGN
                Córdoba nicaragüense = NIO
                Corona noruega = NOK
                Rupia nepalí = NPR
                Dólar neozelandés = NZD
                Rial omaní = OMR
                Balboa panameño = PAB
                Sol peruano = PEN
                Kina papuano = PGK
                Peso filipino = PHP
                Rupia pakistaní = PKR
                Zloty polaco = PLN
                Guaraní paraguayo = PYG
                Riyal catarí = QAR
                Leu rumano = RON
                Dinar serbio = RSD
                Rublo ruso = RUB
                Franco ruandés = RWF
                Riyal saudí = SAR
                Dólar de las Islas Salomón = SBD
                Rupia seychellense = SCR
                Libra sudanesa = SDG
                Corona sueca = SEK
                Dólar singapurense = SGD
                Libra de Santa Elena = SHP
                Leone de Sierra Leona = SLE
                Leone antiguo = SLL
                Chelín somalí = SOS
                Dólar surinamés = SRD
                Libra sursudanesa = SSP
                Dobra santotomense = STN
                Libra siria = SYP
                Lilangeni suazi = SZL
                Baht tailandés = THB
                Somoni tayiko = TJS
                Manat turcomano = TMT
                Dinar tunecino = TND
                Paʻanga tongano = TOP
                Lira turca = TRY
                Dólar trinitense = TTD
                Dólar tuvaluano = TVD
                Nuevo dólar taiwanés = TWD
                Chelín tanzano = TZS
                Grivna ucraniana = UAH
                Chelín ugandés = UGX
                Peso uruguayo = UYU
                Som uzbeko = UZS
                Bolívar venezolano = VES
                Dong vietnamita = VND
                Vatu vanuatuense = VUV
                Tala samoano = WST
                Franco CFA (África central) = XAF
                Dólar del Caribe Oriental = XCD
                Unidad comercial caribeña = XCG
                Derechos especiales de giro (FMI) = XDR
                Franco CFA (África occidental) = XOF
                Franco CFP = XPF
                Rial yemení = YER
                Rand sudafricano = ZAR
                Kwacha zambiano = ZMW
                Dólar zimbabuense (nuevo) = ZWG
                Dólar zimbabuense (antiguo) = ZWL
                """;
        System.out.println(monedas);
    }


}
