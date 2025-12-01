
import java.util.Scanner;

public class ConversionMenu{

    Scanner scanner = new Scanner(System.in);
    boolean running = true;
    Request request = new Request();

    public void start(){
        System.out.println("Bienvenido al Conversor de monedas!");

        while(running){
            opciones();

            String input = scanner.nextLine().trim().toUpperCase();

            switch (input) {
                case "1" -> {
                    CalcularCambio calcularCambio = new CalcularCambio(scanner, request);
                    calcularCambio.start();
                }
                case "2" -> codigoMonedas();
                case "3" -> running = false;
                default -> {
                    System.out.println("Input invalido");
                    System.out.println("Intenta otra vez");
                }
            }
        }
        System.out.println("El programa finalizó");

    }

    public void opciones(){
        System.out.println("1) Conversion");
        System.out.println("2) Códigos de monedas");
        System.out.println("3) Salir");
    }

    public void codigoMonedas(){
        String monedas = """
                USD = Dólar estadounidense
                AED = Dirham de Emiratos Árabes Unidos
                AFN = Afgani afgano
                ALL = Lek albanés
                AMD = Dram armenio
                ANG = Florín antillano neerlandés
                AOA = Kwanza angoleño
                ARS = Peso argentino
                AUD = Dólar australiano
                AWG = Florín de Aruba
                AZN = Manat azerbaiyano
                BAM = Marco bosnioherzegovino
                BBD = Dólar de Barbados
                BDT = Taka de Bangladés
                BGN = Lev búlgaro
                BHD = Dinar bahreiní
                BIF = Franco burundés
                BMD = Dólar bermudeño
                BND = Dólar de Brunéi
                BOB = Boliviano
                BRL = Real brasileño
                BSD = Dólar bahameño
                BTN = Ngultrum butanés
                BWP = Pula de Botsuana
                BYN = Rublo bielorruso
                BZD = Dólar beliceño
                CAD = Dólar canadiense
                CDF = Franco congoleño
                CHF = Franco suizo
                CLF = Unidad de fomento chilena
                CLP = Peso chileno
                CNH = Yuan chino offshore
                CNY = Yuan chino
                COP = Peso colombiano
                CRC = Colón costarricense
                CUP = Peso cubano
                CVE = Escudo caboverdiano
                CZK = Corona checa
                DJF = Franco yibutiano
                DKK = Corona danesa
                DOP = Peso dominicano
                DZD = Dinar argelino
                EGP = Libra egipcia
                ERN = Nakfa eritreo
                ETB = Birr etíope
                EUR = Euro
                FJD = Dólar fiyiano
                FKP = Libra malvinense
                FOK = Corona feroesa
                GBP = Libra esterlina
                GEL = Lari georgiano
                GGP = Libra de Guernsey
                GHS = Cedi ghanés
                GIP = Libra de Gibraltar
                GMD = Dalasi gambiano
                GNF = Franco guineano
                GTQ = Quetzal guatemalteco
                GYD = Dólar guyanés
                HKD = Dólar hongkonés
                HNL = Lempira hondureño
                HRK = Kuna croata (legacy)
                HTG = Gourde haitiano
                HUF = Forinto húngaro
                IDR = Rupia indonesia
                ILS = Nuevo séquel israelí
                IMP = Libra de Isla de Man
                INR = Rupia india
                IQD = Dinar iraquí
                IRR = Rial iraní
                ISK = Corona islandesa
                JEP = Libra de Jersey
                JMD = Dólar jamaiquino
                JOD = Dinar jordano
                JPY = Yen japonés
                KES = Chelín keniano
                KGS = Som kirguís
                KHR = Riel camboyano
                KID = Dólar de Kiribati
                KMF = Franco comorense
                KRW = Won surcoreano
                KWD = Dinar kuwaití
                KYD = Dólar caimano
                KZT = Tenge kazajo
                LAK = Kip laosiano
                LBP = Libra libanesa
                LKR = Rupia de Sri Lanka
                LRD = Dólar liberiano
                LSL = Loti lesothense
                LYD = Dinar libio
                MAD = Dírham marroquí
                MDL = Leu moldavo
                MGA = Ariary malgache
                MKD = Dinar macedonio
                MMK = Kyat birmano
                MNT = Tugrik mongol
                MOP = Pataca macaense
                MRU = Ouguiya mauritano
                MUR = Rupia mauricia
                MVR = Rufiyaa maldiva
                MWK = Kwacha malauí
                MXN = Peso mexicano
                MYR = Ringgit malayo
                MZN = Metical mozambiqueño
                NAD = Dólar namibio
                NGN = Naira nigeriana
                NIO = Córdoba nicaragüense
                NOK = Corona noruega
                NPR = Rupia nepalí
                NZD = Dólar neozelandés
                OMR = Rial omaní
                PAB = Balboa panameño
                PEN = Sol peruano
                PGK = Kina papuano
                PHP = Peso filipino
                PKR = Rupia pakistaní
                PLN = Zloty polaco
                PYG = Guaraní paraguayo
                QAR = Riyal catarí
                RON = Leu rumano
                RSD = Dinar serbio
                RUB = Rublo ruso
                RWF = Franco ruandés
                SAR = Riyal saudí
                SBD = Dólar de las Islas Salomón
                SCR = Rupia seychellense
                SDG = Libra sudanesa
                SEK = Corona sueca
                SGD = Dólar singapurense
                SHP = Libra de Santa Elena
                SLE = Leone de Sierra Leona
                SLL = Leone antiguo (Sierra Leona)
                SOS = Chelín somalí
                SRD = Dólar surinamés
                SSP = Libra sursudanesa
                STN = Dobra santotomense
                SYP = Libra siria
                SZL = Lilangeni suazi
                THB = Baht tailandés
                TJS = Somoni tayiko
                TMT = Manat turcomano
                TND = Dinar tunecino
                TOP = Paʻanga tongano
                TRY = Lira turca
                TTD = Dólar trinitense
                TVD = Dólar tuvaluano
                TWD = Nuevo dólar taiwanés
                TZS = Chelín tanzano
                UAH = Grivna ucraniana
                UGX = Chelín ugandés
                UYU = Peso uruguayo
                UZS = Som uzbeko
                VES = Bolívar venezolano
                VND = Dong vietnamita
                VUV = Vatu vanuatuense
                WST = Tala samoano
                XAF = Franco CFA (África central)
                XCD = Dólar del Caribe Oriental
                XCG = Unidad comercial caribeña
                XDR = Derechos especiales de giro (FMI)
                XOF = Franco CFA (África occidental)
                XPF = Franco CFP
                YER = Rial yemení
                ZAR = Rand sudafricano
                ZMW = Kwacha zambiano
                ZWG = Dólar zimbabuense (nuevo)
                ZWL = Dólar zimbabuense (antiguo)
                """;
        System.out.println(monedas);
    }
}
