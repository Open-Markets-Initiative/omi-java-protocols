package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CrossingOrderFuturesAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CrossingOrderOptionsAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MassQuotesAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OptionsAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RfqFuturesAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RfqOptionsAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityResponseType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SelfBlockAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.StopsAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TestMarketIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.UdsFuturesAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.UdsOptionsAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the SecurityDefinitionReportProductMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionReport_ProductMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionReportProductMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Report Product Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 55;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 4;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 5;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 9;

    /**
     * Where {@link #noRpts()} starts, from the message's start.
     */
    public static final int NO_RPTS_OFFSET = 13;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 17;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 21;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 25;

    /**
     * Where {@link #mifidRegulatedMarket()} starts, from the message's start.
     */
    public static final int MIFID_REGULATED_MARKET_OFFSET = 37;

    /**
     * Where {@link #testMarketIndicator()} starts, from the message's start.
     */
    public static final int TEST_MARKET_INDICATOR_OFFSET = 38;

    /**
     * Where {@link #stopsAllowed()} starts, from the message's start.
     */
    public static final int STOPS_ALLOWED_OFFSET = 39;

    /**
     * Where {@link #optionsAllowed()} starts, from the message's start.
     */
    public static final int OPTIONS_ALLOWED_OFFSET = 40;

    /**
     * Where {@link #udsOptionsAllowed()} starts, from the message's start.
     */
    public static final int UDS_OPTIONS_ALLOWED_OFFSET = 41;

    /**
     * Where {@link #udsFuturesAllowed()} starts, from the message's start.
     */
    public static final int UDS_FUTURES_ALLOWED_OFFSET = 42;

    /**
     * Where {@link #massQuotesAllowed()} starts, from the message's start.
     */
    public static final int MASS_QUOTES_ALLOWED_OFFSET = 43;

    /**
     * Where {@link #rfqFuturesAllowed()} starts, from the message's start.
     */
    public static final int RFQ_FUTURES_ALLOWED_OFFSET = 44;

    /**
     * Where {@link #rfqOptionsAllowed()} starts, from the message's start.
     */
    public static final int RFQ_OPTIONS_ALLOWED_OFFSET = 45;

    /**
     * Where {@link #crossingOrderFuturesAllowed()} starts, from the message's start.
     */
    public static final int CROSSING_ORDER_FUTURES_ALLOWED_OFFSET = 46;

    /**
     * Where {@link #crossingOrderOptionsAllowed()} starts, from the message's start.
     */
    public static final int CROSSING_ORDER_OPTIONS_ALLOWED_OFFSET = 47;

    /**
     * Where {@link #selfBlockAllowed()} starts, from the message's start.
     */
    public static final int SELF_BLOCK_ALLOWED_OFFSET = 48;

    /**
     * Where {@link #productNameProductNameLength()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_PRODUCT_NAME_LENGTH_OFFSET = 49;

    /**
     * Where {@link #productNameData()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_DATA_OFFSET = 51;

    private final TextView productTypeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView productNameDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView productDescDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView productGroupDataView = new TextView(0, (byte) ' ', false, false);

    private int productNameDataStart;

    private int productNameDataEnd;

    private int productDescDataStart;

    private int productDescDataEnd;

    private int productGroupDataStart;

    private int productGroupDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionReportProductMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = PRODUCT_NAME_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = productNameProductNameLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Product Message states a Product Name Data of " + count + " bytes");
        }
        productNameDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        productNameDataEnd = (int) at;

        at = productNameDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = productDescProductDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Product Message states a Product Desc Data of " + count + " bytes");
        }
        productDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        productDescDataEnd = (int) at;

        at = productDescDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = productGroupProductGroupLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Product Message states a Product Group Data of " + count + " bytes");
        }
        productGroupDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        productGroupDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * securityReqID
     *
     * @return the value
     */
    public int securityReqId() {
        return Codec.getIntLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityResponseType
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * securityResponseType
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * securityResponseID
     *
     * @return the value
     */
    public int securityResponseId() {
        return Codec.getIntLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeId() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * noRpts
     *
     * @return the value
     */
    public int noRpts() {
        return Codec.getIntLE(buffer, offset + NO_RPTS_OFFSET);
    }

    /**
     * listSeqNo
     *
     * @return the value
     */
    public int listSeqNo() {
        return Codec.getIntLE(buffer, offset + LIST_SEQ_NO_OFFSET);
    }

    /**
     * productID
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * productType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productType() {
        return productTypeView.wrap(buffer, offset + PRODUCT_TYPE_OFFSET);
    }

    /**
     * mifidRegulatedMarket
     *
     * @return the value, or null when the protocol declares none for {@link #mifidRegulatedMarketRaw()}
     */
    public MifidRegulatedMarket mifidRegulatedMarket() {
        return MifidRegulatedMarket.get(mifidRegulatedMarketRaw());
    }

    /**
     * mifidRegulatedMarket
     *
     * @return the value as it was sent
     */
    public short mifidRegulatedMarketRaw() {
        return (short) (buffer.getByte(offset + MIFID_REGULATED_MARKET_OFFSET) & 0xFF);
    }

    /**
     * testMarketIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #testMarketIndicatorRaw()}
     */
    public TestMarketIndicator testMarketIndicator() {
        return TestMarketIndicator.get(testMarketIndicatorRaw());
    }

    /**
     * testMarketIndicator
     *
     * @return the value as it was sent
     */
    public short testMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + TEST_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * stopsAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #stopsAllowedRaw()}
     */
    public StopsAllowed stopsAllowed() {
        return StopsAllowed.get(stopsAllowedRaw());
    }

    /**
     * stopsAllowed
     *
     * @return the value as it was sent
     */
    public short stopsAllowedRaw() {
        return (short) (buffer.getByte(offset + STOPS_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * optionsAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #optionsAllowedRaw()}
     */
    public OptionsAllowed optionsAllowed() {
        return OptionsAllowed.get(optionsAllowedRaw());
    }

    /**
     * optionsAllowed
     *
     * @return the value as it was sent
     */
    public short optionsAllowedRaw() {
        return (short) (buffer.getByte(offset + OPTIONS_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * udsOptionsAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #udsOptionsAllowedRaw()}
     */
    public UdsOptionsAllowed udsOptionsAllowed() {
        return UdsOptionsAllowed.get(udsOptionsAllowedRaw());
    }

    /**
     * udsOptionsAllowed
     *
     * @return the value as it was sent
     */
    public short udsOptionsAllowedRaw() {
        return (short) (buffer.getByte(offset + UDS_OPTIONS_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * udsFuturesAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #udsFuturesAllowedRaw()}
     */
    public UdsFuturesAllowed udsFuturesAllowed() {
        return UdsFuturesAllowed.get(udsFuturesAllowedRaw());
    }

    /**
     * udsFuturesAllowed
     *
     * @return the value as it was sent
     */
    public short udsFuturesAllowedRaw() {
        return (short) (buffer.getByte(offset + UDS_FUTURES_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * massQuotesAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #massQuotesAllowedRaw()}
     */
    public MassQuotesAllowed massQuotesAllowed() {
        return MassQuotesAllowed.get(massQuotesAllowedRaw());
    }

    /**
     * massQuotesAllowed
     *
     * @return the value as it was sent
     */
    public short massQuotesAllowedRaw() {
        return (short) (buffer.getByte(offset + MASS_QUOTES_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * rfqFuturesAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #rfqFuturesAllowedRaw()}
     */
    public RfqFuturesAllowed rfqFuturesAllowed() {
        return RfqFuturesAllowed.get(rfqFuturesAllowedRaw());
    }

    /**
     * rfqFuturesAllowed
     *
     * @return the value as it was sent
     */
    public short rfqFuturesAllowedRaw() {
        return (short) (buffer.getByte(offset + RFQ_FUTURES_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * rfqOptionsAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #rfqOptionsAllowedRaw()}
     */
    public RfqOptionsAllowed rfqOptionsAllowed() {
        return RfqOptionsAllowed.get(rfqOptionsAllowedRaw());
    }

    /**
     * rfqOptionsAllowed
     *
     * @return the value as it was sent
     */
    public short rfqOptionsAllowedRaw() {
        return (short) (buffer.getByte(offset + RFQ_OPTIONS_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * crossingOrderFuturesAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #crossingOrderFuturesAllowedRaw()}
     */
    public CrossingOrderFuturesAllowed crossingOrderFuturesAllowed() {
        return CrossingOrderFuturesAllowed.get(crossingOrderFuturesAllowedRaw());
    }

    /**
     * crossingOrderFuturesAllowed
     *
     * @return the value as it was sent
     */
    public short crossingOrderFuturesAllowedRaw() {
        return (short) (buffer.getByte(offset + CROSSING_ORDER_FUTURES_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * crossingOrderOptionsAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #crossingOrderOptionsAllowedRaw()}
     */
    public CrossingOrderOptionsAllowed crossingOrderOptionsAllowed() {
        return CrossingOrderOptionsAllowed.get(crossingOrderOptionsAllowedRaw());
    }

    /**
     * crossingOrderOptionsAllowed
     *
     * @return the value as it was sent
     */
    public short crossingOrderOptionsAllowedRaw() {
        return (short) (buffer.getByte(offset + CROSSING_ORDER_OPTIONS_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * selfBlockAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #selfBlockAllowedRaw()}
     */
    public SelfBlockAllowed selfBlockAllowed() {
        return SelfBlockAllowed.get(selfBlockAllowedRaw());
    }

    /**
     * selfBlockAllowed
     *
     * @return the value as it was sent
     */
    public short selfBlockAllowedRaw() {
        return (short) (buffer.getByte(offset + SELF_BLOCK_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * Product Name Length
     *
     * @return the value
     */
    public int productNameProductNameLength() {
        return Codec.getShortLE(buffer, offset + PRODUCT_NAME_PRODUCT_NAME_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Product Name Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView productNameData() {
        return productNameDataView.wrap(buffer, offset + PRODUCT_NAME_DATA_OFFSET, productNameDataEnd - productNameDataStart);
    }

    /**
     * Product Desc Length
     *
     * @return the value
     */
    public int productDescProductDescLength() {
        return Codec.getShortLE(buffer, offset + offsetOfProductDescProductDescLength()) & 0xFFFF;
    }

    private int offsetOfProductDescProductDescLength() {
        return productNameDataEnd;
    }

    /**
     * Product Desc Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView productDescData() {
        return productDescDataView.wrap(buffer, offset + offsetOfProductDescData(), productDescDataEnd - productDescDataStart);
    }

    private int offsetOfProductDescData() {
        return productNameDataEnd + 2;
    }

    /**
     * Product Group Length
     *
     * @return the value
     */
    public int productGroupProductGroupLength() {
        return Codec.getShortLE(buffer, offset + offsetOfProductGroupProductGroupLength()) & 0xFFFF;
    }

    private int offsetOfProductGroupProductGroupLength() {
        return productDescDataEnd;
    }

    /**
     * Product Group Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView productGroupData() {
        return productGroupDataView.wrap(buffer, offset + offsetOfProductGroupData(), productGroupDataEnd - productGroupDataStart);
    }

    private int offsetOfProductGroupData() {
        return productDescDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        builder.append(", securityResponseId=").append(securityResponseId());
        builder.append(", marketTypeId=").append(marketTypeId());
        builder.append(", noRpts=").append(noRpts());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", productId=").append(productId());
        builder.append(", productType=").append(productType());
        MifidRegulatedMarket mifidRegulatedMarket = mifidRegulatedMarket();
        if (mifidRegulatedMarket == null) {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarketRaw());
        }
        else {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarket.name());
        }
        TestMarketIndicator testMarketIndicator = testMarketIndicator();
        if (testMarketIndicator == null) {
            builder.append(", testMarketIndicator=").append(testMarketIndicatorRaw());
        }
        else {
            builder.append(", testMarketIndicator=").append(testMarketIndicator.name());
        }
        StopsAllowed stopsAllowed = stopsAllowed();
        if (stopsAllowed == null) {
            builder.append(", stopsAllowed=").append(stopsAllowedRaw());
        }
        else {
            builder.append(", stopsAllowed=").append(stopsAllowed.name());
        }
        OptionsAllowed optionsAllowed = optionsAllowed();
        if (optionsAllowed == null) {
            builder.append(", optionsAllowed=").append(optionsAllowedRaw());
        }
        else {
            builder.append(", optionsAllowed=").append(optionsAllowed.name());
        }
        UdsOptionsAllowed udsOptionsAllowed = udsOptionsAllowed();
        if (udsOptionsAllowed == null) {
            builder.append(", udsOptionsAllowed=").append(udsOptionsAllowedRaw());
        }
        else {
            builder.append(", udsOptionsAllowed=").append(udsOptionsAllowed.name());
        }
        UdsFuturesAllowed udsFuturesAllowed = udsFuturesAllowed();
        if (udsFuturesAllowed == null) {
            builder.append(", udsFuturesAllowed=").append(udsFuturesAllowedRaw());
        }
        else {
            builder.append(", udsFuturesAllowed=").append(udsFuturesAllowed.name());
        }
        MassQuotesAllowed massQuotesAllowed = massQuotesAllowed();
        if (massQuotesAllowed == null) {
            builder.append(", massQuotesAllowed=").append(massQuotesAllowedRaw());
        }
        else {
            builder.append(", massQuotesAllowed=").append(massQuotesAllowed.name());
        }
        RfqFuturesAllowed rfqFuturesAllowed = rfqFuturesAllowed();
        if (rfqFuturesAllowed == null) {
            builder.append(", rfqFuturesAllowed=").append(rfqFuturesAllowedRaw());
        }
        else {
            builder.append(", rfqFuturesAllowed=").append(rfqFuturesAllowed.name());
        }
        RfqOptionsAllowed rfqOptionsAllowed = rfqOptionsAllowed();
        if (rfqOptionsAllowed == null) {
            builder.append(", rfqOptionsAllowed=").append(rfqOptionsAllowedRaw());
        }
        else {
            builder.append(", rfqOptionsAllowed=").append(rfqOptionsAllowed.name());
        }
        CrossingOrderFuturesAllowed crossingOrderFuturesAllowed = crossingOrderFuturesAllowed();
        if (crossingOrderFuturesAllowed == null) {
            builder.append(", crossingOrderFuturesAllowed=").append(crossingOrderFuturesAllowedRaw());
        }
        else {
            builder.append(", crossingOrderFuturesAllowed=").append(crossingOrderFuturesAllowed.name());
        }
        CrossingOrderOptionsAllowed crossingOrderOptionsAllowed = crossingOrderOptionsAllowed();
        if (crossingOrderOptionsAllowed == null) {
            builder.append(", crossingOrderOptionsAllowed=").append(crossingOrderOptionsAllowedRaw());
        }
        else {
            builder.append(", crossingOrderOptionsAllowed=").append(crossingOrderOptionsAllowed.name());
        }
        SelfBlockAllowed selfBlockAllowed = selfBlockAllowed();
        if (selfBlockAllowed == null) {
            builder.append(", selfBlockAllowed=").append(selfBlockAllowedRaw());
        }
        else {
            builder.append(", selfBlockAllowed=").append(selfBlockAllowed.name());
        }
        builder.append(", productNameProductNameLength=").append(productNameProductNameLength());
        builder.append(", productNameData=").append(productNameData());
        builder.append(", productDescProductDescLength=").append(productDescProductDescLength());
        builder.append(", productDescData=").append(productDescData());
        builder.append(", productGroupProductGroupLength=").append(productGroupProductGroupLength());
        builder.append(", productGroupData=").append(productGroupData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
