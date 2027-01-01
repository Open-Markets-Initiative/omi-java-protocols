package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AttributedQuote;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CancelInsteadOfSlide;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CustomerOrFirm;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.DisplayInst;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ExecInst;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OpenClose;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OrdType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.TimeInForce;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the OrderAckMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * OrderAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 139;

    /**
     * Where {@link #accountAccountOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_ACCOUNT_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 16;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 24;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 28;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 32;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #origClOrdIdOptional()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 52;

    /**
     * Where {@link #customerOrFirm()} starts, from the message's start.
     */
    public static final int CUSTOMER_OR_FIRM_OFFSET = 60;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 61;

    /**
     * Where {@link #attributedQuote()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OFFSET = 62;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 63;

    /**
     * Where {@link #cancelInsteadOfSlide()} starts, from the message's start.
     */
    public static final int CANCEL_INSTEAD_OF_SLIDE_OFFSET = 64;

    /**
     * Where {@link #displayInst()} starts, from the message's start.
     */
    public static final int DISPLAY_INST_OFFSET = 65;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 66;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 67;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 68;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 72;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 76;

    /**
     * Where {@link #optionalData()} starts, from the message's start.
     */
    public static final int OPTIONAL_DATA_OFFSET = 80;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 96;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 100;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 103;

    /**
     * Where {@link #pricePrice8Optional()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_8_OPTIONAL_OFFSET = 104;

    /**
     * The decimal places of {@link #pricePrice8Optional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_8_OPTIONAL_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 112;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 116;

    /**
     * Where {@link #effectiveLimitPrice()} starts, from the message's start.
     */
    public static final int EFFECTIVE_LIMIT_PRICE_OFFSET = 120;

    /**
     * The decimal places of {@link #effectiveLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EFFECTIVE_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #displayPrice()} starts, from the message's start.
     */
    public static final int DISPLAY_PRICE_OFFSET = 128;

    /**
     * The decimal places of {@link #displayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 136;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 137;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 138;

    private final TextView accountAccountOptionalView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView optionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAckMessage() {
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
     * account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountAccountOptional() {
        return accountAccountOptionalView.wrap(buffer, offset + ACCOUNT_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * origClOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdIdOptional() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OPTIONAL_OFFSET);
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * customerOrFirm
     *
     * @return the value, or null when the protocol declares none for {@link #customerOrFirmRaw()}
     */
    public CustomerOrFirm customerOrFirm() {
        return CustomerOrFirm.get(customerOrFirmRaw());
    }

    /**
     * customerOrFirm
     *
     * @return the value as it was sent
     */
    public byte customerOrFirmRaw() {
        return buffer.getByte(offset + CUSTOMER_OR_FIRM_OFFSET);
    }

    /**
     * openClose
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * openClose
     *
     * @return the value as it was sent
     */
    public byte openCloseRaw() {
        return buffer.getByte(offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * attributedQuote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * attributedQuote
     *
     * @return the value as it was sent
     */
    public byte attributedQuoteRaw() {
        return buffer.getByte(offset + ATTRIBUTED_QUOTE_OFFSET);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OFFSET);
    }

    /**
     * cancelInsteadOfSlide
     *
     * @return the value, or null when the protocol declares none for {@link #cancelInsteadOfSlideRaw()}
     */
    public CancelInsteadOfSlide cancelInsteadOfSlide() {
        return CancelInsteadOfSlide.get(cancelInsteadOfSlideRaw());
    }

    /**
     * cancelInsteadOfSlide
     *
     * @return the value as it was sent
     */
    public byte cancelInsteadOfSlideRaw() {
        return buffer.getByte(offset + CANCEL_INSTEAD_OF_SLIDE_OFFSET);
    }

    /**
     * displayInst
     *
     * @return the value, or null when the protocol declares none for {@link #displayInstRaw()}
     */
    public DisplayInst displayInst() {
        return DisplayInst.get(displayInstRaw());
    }

    /**
     * displayInst
     *
     * @return the value as it was sent
     */
    public byte displayInstRaw() {
        return buffer.getByte(offset + DISPLAY_INST_OFFSET);
    }

    /**
     * execInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * execInst
     *
     * @return the value as it was sent
     */
    public byte execInstRaw() {
        return buffer.getByte(offset + EXEC_INST_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public byte ordTypeRaw() {
        return buffer.getByte(offset + ORD_TYPE_OFFSET);
    }

    /**
     * targetPartyId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyId() {
        return targetPartyIdView.wrap(buffer, offset + TARGET_PARTY_ID_OFFSET);
    }

    /**
     * targetPartyId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyIdRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * auctionId
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntLE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * clearingFirm
     *
     * @return the value
     */
    public long clearingFirm() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * optionalData
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionalData() {
        return optionalDataView.wrap(buffer, offset + OPTIONAL_DATA_OFFSET);
    }

    /**
     * routingFirmId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * routingFirmId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * aiq
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aiq() {
        return aiqView.wrap(buffer, offset + AIQ_OFFSET);
    }

    /**
     * aiq
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aiqRaw() {
        return Codec.getUnsigned3BE(buffer, offset + AIQ_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_8_OPTIONAL_DECIMALS
     */
    public long pricePrice8Optional() {
        return Codec.getLongLE(buffer, offset + PRICE_PRICE_8_OPTIONAL_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * leavesQty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * effectiveLimitPrice
     *
     * @return the raw integer, the value times ten to the power of EFFECTIVE_LIMIT_PRICE_DECIMALS
     */
    public long effectiveLimitPrice() {
        return Codec.getLongLE(buffer, offset + EFFECTIVE_LIMIT_PRICE_OFFSET);
    }

    /**
     * displayPrice
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_PRICE_DECIMALS
     */
    public long displayPrice() {
        return Codec.getLongLE(buffer, offset + DISPLAY_PRICE_OFFSET);
    }

    /**
     * reasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeOptionalRaw()}
     */
    public ReasonCodeOptional reasonCodeOptional() {
        return ReasonCodeOptional.get(reasonCodeOptionalRaw());
    }

    /**
     * reasonCode
     *
     * @return the value as it was sent
     */
    public short reasonCodeOptionalRaw() {
        return (short) (buffer.getByte(offset + REASON_CODE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public byte ackTypeRaw() {
        return buffer.getByte(offset + ACK_TYPE_OFFSET);
    }

    /**
     * throttleIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorRaw()}
     */
    public ThrottleIndicator throttleIndicator() {
        return ThrottleIndicator.get(throttleIndicatorRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("accountAccountOptional=").append(accountAccountOptional());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        builder.append(", origClOrdIdOptional=").append(Long.toUnsignedString(origClOrdIdOptional()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        CustomerOrFirm customerOrFirm = customerOrFirm();
        if (customerOrFirm == null) {
            builder.append(", customerOrFirm=").append(customerOrFirmRaw());
        }
        else {
            builder.append(", customerOrFirm=").append(customerOrFirm.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        AttributedQuote attributedQuote = attributedQuote();
        if (attributedQuote == null) {
            builder.append(", attributedQuote=").append(attributedQuoteRaw());
        }
        else {
            builder.append(", attributedQuote=").append(attributedQuote.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        CancelInsteadOfSlide cancelInsteadOfSlide = cancelInsteadOfSlide();
        if (cancelInsteadOfSlide == null) {
            builder.append(", cancelInsteadOfSlide=").append(cancelInsteadOfSlideRaw());
        }
        else {
            builder.append(", cancelInsteadOfSlide=").append(cancelInsteadOfSlide.name());
        }
        DisplayInst displayInst = displayInst();
        if (displayInst == null) {
            builder.append(", displayInst=").append(displayInstRaw());
        }
        else {
            builder.append(", displayInst=").append(displayInst.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
        builder.append(", auctionId=").append(auctionId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", optionalData=").append(optionalData());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", aiq=").append(aiq());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", pricePrice8Optional=").append(pricePrice8Optional());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", effectiveLimitPrice=").append(effectiveLimitPrice());
        builder.append(", displayPrice=").append(displayPrice());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        ThrottleIndicator throttleIndicator = throttleIndicator();
        if (throttleIndicator == null) {
            builder.append(", throttleIndicator=").append(throttleIndicatorRaw());
        }
        else {
            builder.append(", throttleIndicator=").append(throttleIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
