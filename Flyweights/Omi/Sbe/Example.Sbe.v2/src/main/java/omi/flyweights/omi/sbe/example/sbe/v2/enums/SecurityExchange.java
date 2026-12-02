package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * securityExchange
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityExchange {

    /**
     * Unset
     */
    UNSET(0x0L),

    /**
     * IEX
     */
    IEXG(0x47584549L),

    /**
     * NASDAQ NMS
     */
    XNMS(0x534D4E58L),

    /**
     * NASDAQ BX
     */
    XBOS(0x534F4258L),

    /**
     * NASDAQ PSX
     */
    XPSX(0x58535058L),

    /**
     * CBOE BZX
     */
    BATS(0x53544142L),

    /**
     * CBOE BYX
     */
    BATY(0x59544142L),

    /**
     * CBOE EDGA
     */
    EDGA(0x41474445L),

    /**
     * CBOE EDGX
     */
    EDGX(0x58474445L),

    /**
     * NYSE
     */
    XNYS(0x53594E58L),

    /**
     * NYSE Arca
     */
    ARCX(0x58435241L),

    /**
     * MIAX Pearl
     */
    EPRL(0x4C525045L),

    /**
     * MEMX
     */
    MEMX(0x584D454DL),

    /**
     * CME Globex
     */
    XCME(0x454D4358L),

    /**
     * CBOT
     */
    XCBT(0x54424358L),

    /**
     * CME Currency Market
     */
    CBCM(0x4D434243L),

    /**
     * NYMEX
     */
    XNYM(0x4D594E58L),

    /**
     * COMEX
     */
    XCEC(0x43454358L),

    /**
     * CME FX Spot
     */
    XFXS(0x53584658L),

    /**
     * CME Globex
     */
    GLBX(0x58424C47L),

    /**
     * OPRA NBBO
     */
    NBBO(0x4F42424EL),

    /**
     * Bursa Malaysia
     */
    XKLS(0x534C4B58L),

    /**
     * Dubai Mercantile
     */
    DUMX(0x584D5544L),

    /**
     * Minneapolis Grain
     */
    XMGE(0x45474D58L),

    /**
     * Saudi Exchange (Tadawul)
     */
    XSAU(0x55415358L),

    /**
     * Hong Kong Stock Exchange
     */
    XHKG(0x474B4858L),

    /**
     * Hong Kong Futures Exchange
     */
    XHKF(0x464B4858L),

    /**
     * Korea Exchange
     */
    XKRX(0x58524B58L);

    private static final SecurityExchange[] VALUES = values();

    private final long wire;

    SecurityExchange(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecurityExchange get(long wire) {
        for (SecurityExchange value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
