package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AttributedQuoteOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CancelInsteadOfSlideOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CustomerOrFirm;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.DisplayInst;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ExecInst;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OpenClose;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OrdType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.TimeInForce;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the NewOrderSingleMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * NewOrderSingleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderSingleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Single Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #accountAccountOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_ACCOUNT_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #marketParticipantIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #customerOrFirm()} starts, from the message's start.
     */
    public static final int CUSTOMER_OR_FIRM_OFFSET = 36;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 37;

    /**
     * Where {@link #attributedQuoteOptional()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_QUOTE_OPTIONAL_OFFSET = 38;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 39;

    /**
     * Where {@link #cancelInsteadOfSlideOptional()} starts, from the message's start.
     */
    public static final int CANCEL_INSTEAD_OF_SLIDE_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #displayInst()} starts, from the message's start.
     */
    public static final int DISPLAY_INST_OFFSET = 41;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 42;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 43;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 44;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 48;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 52;

    /**
     * Where {@link #optionalData()} starts, from the message's start.
     */
    public static final int OPTIONAL_DATA_OFFSET = 56;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 72;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 76;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 79;

    /**
     * Where {@link #pricePrice8Optional()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_8_OPTIONAL_OFFSET = 80;

    /**
     * The decimal places of {@link #pricePrice8Optional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_8_OPTIONAL_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 88;

    private final TextView accountAccountOptionalView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView marketParticipantIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView optionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderSingleMessage() {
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
    public TextView marketParticipantIdOptional() {
        return marketParticipantIdOptionalView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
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
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteOptionalRaw()}
     */
    public AttributedQuoteOptional attributedQuoteOptional() {
        return AttributedQuoteOptional.get(attributedQuoteOptionalRaw());
    }

    /**
     * attributedQuote
     *
     * @return the value as it was sent
     */
    public byte attributedQuoteOptionalRaw() {
        return buffer.getByte(offset + ATTRIBUTED_QUOTE_OPTIONAL_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #cancelInsteadOfSlideOptionalRaw()}
     */
    public CancelInsteadOfSlideOptional cancelInsteadOfSlideOptional() {
        return CancelInsteadOfSlideOptional.get(cancelInsteadOfSlideOptionalRaw());
    }

    /**
     * cancelInsteadOfSlide
     *
     * @return the value as it was sent
     */
    public byte cancelInsteadOfSlideOptionalRaw() {
        return buffer.getByte(offset + CANCEL_INSTEAD_OF_SLIDE_OPTIONAL_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("accountAccountOptional=").append(accountAccountOptional());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantIdOptional=").append(marketParticipantIdOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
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
        AttributedQuoteOptional attributedQuoteOptional = attributedQuoteOptional();
        if (attributedQuoteOptional == null) {
            builder.append(", attributedQuoteOptional=").append(attributedQuoteOptionalRaw());
        }
        else {
            builder.append(", attributedQuoteOptional=").append(attributedQuoteOptional.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        CancelInsteadOfSlideOptional cancelInsteadOfSlideOptional = cancelInsteadOfSlideOptional();
        if (cancelInsteadOfSlideOptional == null) {
            builder.append(", cancelInsteadOfSlideOptional=").append(cancelInsteadOfSlideOptionalRaw());
        }
        else {
            builder.append(", cancelInsteadOfSlideOptional=").append(cancelInsteadOfSlideOptional.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
