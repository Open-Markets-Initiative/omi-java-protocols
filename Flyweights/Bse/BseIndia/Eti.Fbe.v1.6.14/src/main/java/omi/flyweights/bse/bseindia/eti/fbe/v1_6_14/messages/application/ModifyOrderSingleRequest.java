package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplSeqIndicator;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ExecInst;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrdType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.PriceValidityCheckType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Side;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TimeInForce;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the ModifyOrderSingleRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderSingleRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Single Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 242;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 18;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 26;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 34;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 50;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #maxPricePercentage()} starts, from the message's start.
     */
    public static final int MAX_PRICE_PERCENTAGE_OFFSET = 58;

    /**
     * The decimal places of {@link #maxPricePercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_PERCENTAGE_DECIMALS = 8;

    /**
     * Where {@link #senderLocationId()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 66;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 74;

    /**
     * Where {@link #messageTag()} starts, from the message's start.
     */
    public static final int MESSAGE_TAG_OFFSET = 94;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 98;

    /**
     * Where {@link #maxShow()} starts, from the message's start.
     */
    public static final int MAX_SHOW_OFFSET = 102;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 106;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 110;

    /**
     * Where {@link #simpleSecurityId()} starts, from the message's start.
     */
    public static final int SIMPLE_SECURITY_ID_OFFSET = 114;

    /**
     * Where {@link #targetPartyIdSessionId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_SESSION_ID_OFFSET = 118;

    /**
     * Where {@link #regulatoryId()} starts, from the message's start.
     */
    public static final int REGULATORY_ID_OFFSET = 122;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 128;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 133;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the message's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 140;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 149;

    /**
     * Where {@link #applSeqIndicator()} starts, from the message's start.
     */
    public static final int APPL_SEQ_INDICATOR_OFFSET = 150;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 151;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 152;

    /**
     * Where {@link #priceValidityCheckType()} starts, from the message's start.
     */
    public static final int PRICE_VALIDITY_CHECK_TYPE_OFFSET = 153;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 154;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 155;

    /**
     * Where {@link #rolloverFlag()} starts, from the message's start.
     */
    public static final int ROLLOVER_FLAG_OFFSET = 156;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 157;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 158;

    /**
     * Where {@link #deltaQtyFlag()} starts, from the message's start.
     */
    public static final int DELTA_QTY_FLAG_OFFSET = 159;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 160;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 162;

    /**
     * Where {@link #partyIdLocationId()} starts, from the message's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 163;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 165;

    /**
     * Where {@link #regulatoryText()} starts, from the message's start.
     */
    public static final int REGULATORY_TEXT_OFFSET = 166;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 186;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 202;

    /**
     * Where {@link #cpCode()} starts, from the message's start.
     */
    public static final int CP_CODE_OFFSET = 214;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 226;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView regulatoryTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderSingleRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Max Price Percentage
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_PERCENTAGE_DECIMALS
     */
    public long maxPricePercentage() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_PERCENTAGE_OFFSET);
    }

    /**
     * Sender Location Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long senderLocationId() {
        return Codec.getLongLE(buffer, offset + SENDER_LOCATION_ID_OFFSET);
    }

    /**
     * Activity Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long activityTime() {
        return Codec.getLongLE(buffer, offset + ACTIVITY_TIME_OFFSET);
    }

    /**
     * Message Tag
     *
     * @return the value
     */
    public int messageTag() {
        return Codec.getIntLE(buffer, offset + MESSAGE_TAG_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Max Show
     *
     * @return the value
     */
    public int maxShow() {
        return Codec.getIntLE(buffer, offset + MAX_SHOW_OFFSET);
    }

    /**
     * Expire Date
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Simple Security Id
     *
     * @return the value
     */
    public long simpleSecurityId() {
        return Codec.getIntLE(buffer, offset + SIMPLE_SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Id Session Id
     *
     * @return the value
     */
    public long targetPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Regulatory Id
     *
     * @return the value
     */
    public long regulatoryId() {
        return Codec.getIntLE(buffer, offset + REGULATORY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdTakeUpTradingFirm() {
        return partyIdTakeUpTradingFirmView.wrap(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdOrderOriginationFirm() {
        return partyIdOrderOriginationFirmView.wrap(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdBeneficiary() {
        return partyIdBeneficiaryView.wrap(buffer, offset + PARTY_ID_BENEFICIARY_OFFSET);
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #applSeqIndicatorRaw()}
     */
    public ApplSeqIndicator applSeqIndicator() {
        return ApplSeqIndicator.get(applSeqIndicatorRaw());
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value as it was sent
     */
    public short applSeqIndicatorRaw() {
        return (short) (buffer.getByte(offset + APPL_SEQ_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price Validity Check Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceValidityCheckTypeRaw()}
     */
    public PriceValidityCheckType priceValidityCheckType() {
        return PriceValidityCheckType.get(priceValidityCheckTypeRaw());
    }

    /**
     * Price Validity Check Type
     *
     * @return the value as it was sent
     */
    public short priceValidityCheckTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_VALIDITY_CHECK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     */
    public short execInstRaw() {
        return (short) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Rollover Flag
     *
     * @return the value
     */
    public short rolloverFlag() {
        return (short) (buffer.getByte(offset + ROLLOVER_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value
     */
    public short tradingSessionSubId() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Trading Capacity
     *
     * @return the value
     */
    public short tradingCapacity() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Delta Qty Flag
     *
     * @return the character
     */
    public char deltaQtyFlag() {
        return (char) (buffer.getByte(offset + DELTA_QTY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return (Codec.getShortBE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Position Effect
     *
     * @return the character
     */
    public char positionEffect() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Party Id Location Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdLocationId() {
        return partyIdLocationIdView.wrap(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdLocationIdRaw() {
        return (Codec.getShortBE(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the character
     */
    public char custOrderHandlingInst() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Regulatory Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView regulatoryText() {
        return regulatoryTextView.wrap(buffer, offset + REGULATORY_TEXT_OFFSET);
    }

    /**
     * Algo Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoId() {
        return algoIdView.wrap(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Cp Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cpCode() {
        return cpCodeView.wrap(buffer, offset + CP_CODE_OFFSET);
    }

    /**
     * Free Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", maxPricePercentage=").append(maxPricePercentage());
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", activityTime=").append(activityTime());
        builder.append(", messageTag=").append(messageTag());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", maxShow=").append(maxShow());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", simpleSecurityId=").append(simpleSecurityId());
        builder.append(", targetPartyIdSessionId=").append(targetPartyIdSessionId());
        builder.append(", regulatoryId=").append(regulatoryId());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        ApplSeqIndicator applSeqIndicator = applSeqIndicator();
        if (applSeqIndicator == null) {
            builder.append(", applSeqIndicator=").append(applSeqIndicatorRaw());
        }
        else {
            builder.append(", applSeqIndicator=").append(applSeqIndicator.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        PriceValidityCheckType priceValidityCheckType = priceValidityCheckType();
        if (priceValidityCheckType == null) {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckTypeRaw());
        }
        else {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        builder.append(", rolloverFlag=").append(rolloverFlag());
        builder.append(", tradingSessionSubId=").append(tradingSessionSubId());
        builder.append(", tradingCapacity=").append(tradingCapacity());
        builder.append(", deltaQtyFlag=").append(deltaQtyFlag());
        builder.append(", account=").append(account());
        builder.append(", positionEffect=").append(positionEffect());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst());
        builder.append(", regulatoryText=").append(regulatoryText());
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        builder.append(", freeText=").append(freeText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
