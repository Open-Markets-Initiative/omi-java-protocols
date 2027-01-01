package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.AttributedQuote;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.AutoMatch;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Compression;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.CrossPrioritization;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.CrossType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityTradeVenue;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.ExecInst;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Ors;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.PutOrCall;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.SessionEligibility;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the NewOrderCrossMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Order Cross message contains the details for both the agency (initiating) and contra side(s) of a cross order (such as an AIM order).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 0;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 20;

    /**
     * Where {@link #crossPrioritization()} starts, from the message's start.
     */
    public static final int CROSS_PRIORITIZATION_OFFSET = 21;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 22;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #orderQtyLong()} starts, from the message's start.
     */
    public static final int ORDER_QTY_LONG_OFFSET = 30;

    /**
     * Where {@link #numberOfNewOrderCrossBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_ORDER_CROSS_BITFIELDS_OFFSET = 34;

    /**
     * Where {@link #newOrderCrossBitfield1()} starts, from the message's start.
     */
    public static final int NEW_ORDER_CROSS_BITFIELD_1_OFFSET = 35;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #autoMatchPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUTO_MATCH_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #equityTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUITY_TRADE_PRICE_DECIMALS = 4;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView equityBuyClearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView equitySellClearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrikePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPutOrCall()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAttributedQuote()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTargetPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAutoMatch()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAutoMatchPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastPriority()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccount()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmtaNumber()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingAccount()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingOptionalData()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientIdAttr()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityTradePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityTradeSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityTradeVenue()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityTransactTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityBuyClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquitySellClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSessionEligibility()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCompression()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrs()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFrequentTraderId()) {
            length += 6;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Corresponds to CrossType (549) in Cboe FIX. Type of auction order being submitted. This indicates the type of auction that will be initiated upon order entry.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe Fix. Indicates which side of the cross order will be pri-oritized for execution. This identifies the Agency
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * Corresponds to CrossPrioritization (550) in Cboe Fix. Indicates which side of the cross order will be pri-oritized for execution. This identifies the Agency
     *
     * @return the value as it was sent
     */
    public char crossPrioritizationRaw() {
        return (char) (buffer.getByte(offset + CROSS_PRIORITIZATION_OFFSET) & 0xFF);
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Order quantity. System limit is 999,999 shares.
     *
     * @return the value
     */
    public long orderQtyLong() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfNewOrderCrossBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_ORDER_CROSS_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newOrderCrossBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossBitfield1() {
        return numberOfNewOrderCrossBitfields() >= 1L;
    }

    /**
     * BitSet NewOrderCross byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossBitfield1()} says it is not on the wire
     */
    public byte newOrderCrossBitfield1() {
        if (!hasNewOrderCrossBitfield1()) {
            throw new IllegalStateException("New Order Cross Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_ORDER_CROSS_BITFIELD_1_OFFSET);
    }

    /**
     * New Order Cross Bitfield 1 Symbol
     *
     * @return bit 0 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1Symbol() {
        return (newOrderCrossBitfield1() & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Maturity Date
     *
     * @return bit 1 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1MaturityDate() {
        return ((newOrderCrossBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Strike Price
     *
     * @return bit 2 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1StrikePrice() {
        return ((newOrderCrossBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Put Or Call
     *
     * @return bit 3 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1PutOrCall() {
        return ((newOrderCrossBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Exec Inst
     *
     * @return bit 4 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1ExecInst() {
        return ((newOrderCrossBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Attributed Quote
     *
     * @return bit 5 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1AttributedQuote() {
        return ((newOrderCrossBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Target Party Id
     *
     * @return bit 6 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1TargetPartyId() {
        return ((newOrderCrossBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 1 Prevent Match
     *
     * @return bit 7 of {@link #newOrderCrossBitfield1()}
     */
    public boolean newOrderCrossBitfield1NewOrderCrossBitfield1PreventMatch() {
        return ((newOrderCrossBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #newOrderCrossBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossBitfield2() {
        return numberOfNewOrderCrossBitfields() >= 2L;
    }

    /**
     * BitSet NewOrderCross byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossBitfield2()} says it is not on the wire
     */
    public byte newOrderCrossBitfield2() {
        if (!hasNewOrderCrossBitfield2()) {
            throw new IllegalStateException("New Order Cross Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossBitfield2());
    }

    /**
     * New Order Cross Bitfield 2 Auto Match
     *
     * @return bit 0 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2AutoMatch() {
        return (newOrderCrossBitfield2() & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Auto Match Price
     *
     * @return bit 1 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2AutoMatchPrice() {
        return ((newOrderCrossBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Last Priority
     *
     * @return bit 2 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2LastPriority() {
        return ((newOrderCrossBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Account
     *
     * @return bit 3 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2Account() {
        return ((newOrderCrossBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Cmta Number
     *
     * @return bit 4 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2CmtaNumber() {
        return ((newOrderCrossBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Clearing Account
     *
     * @return bit 5 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2ClearingAccount() {
        return ((newOrderCrossBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Routing Firm Id
     *
     * @return bit 6 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2RoutingFirmId() {
        return ((newOrderCrossBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 2 Clearing Optional Data
     *
     * @return bit 7 of {@link #newOrderCrossBitfield2()}
     */
    public boolean newOrderCrossBitfield2NewOrderCrossBitfield2ClearingOptionalData() {
        return ((newOrderCrossBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossBitfield2() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderCrossBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossBitfield3() {
        return numberOfNewOrderCrossBitfields() >= 3L;
    }

    /**
     * BitSet NewOrderCross byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossBitfield3()} says it is not on the wire
     */
    public byte newOrderCrossBitfield3() {
        if (!hasNewOrderCrossBitfield3()) {
            throw new IllegalStateException("New Order Cross Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossBitfield3());
    }

    /**
     * New Order Cross Bitfield 3 Client Id Attr
     *
     * @return bit 0 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3ClientIdAttr() {
        return (newOrderCrossBitfield3() & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Trade Price
     *
     * @return bit 1 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradePrice() {
        return ((newOrderCrossBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Trade Size
     *
     * @return bit 2 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradeSize() {
        return ((newOrderCrossBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Trade Venue
     *
     * @return bit 3 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradeVenue() {
        return ((newOrderCrossBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Transact Time
     *
     * @return bit 4 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquityTransactTime() {
        return ((newOrderCrossBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Buy Clearing Firm
     *
     * @return bit 5 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquityBuyClearingFirm() {
        return ((newOrderCrossBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Equity Sell Clearing Firm
     *
     * @return bit 6 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3EquitySellClearingFirm() {
        return ((newOrderCrossBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 3 Session Eligibility
     *
     * @return bit 7 of {@link #newOrderCrossBitfield3()}
     */
    public boolean newOrderCrossBitfield3NewOrderCrossBitfield3SessionEligibility() {
        return ((newOrderCrossBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossBitfield3() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderCrossBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossBitfield4() {
        return numberOfNewOrderCrossBitfields() >= 4L;
    }

    /**
     * BitSet NewOrderCross byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossBitfield4()} says it is not on the wire
     */
    public byte newOrderCrossBitfield4() {
        if (!hasNewOrderCrossBitfield4()) {
            throw new IllegalStateException("New Order Cross Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossBitfield4());
    }

    /**
     * New Order Cross Bitfield 4 Compression
     *
     * @return bit 0 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Compression() {
        return (newOrderCrossBitfield4() & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Ors
     *
     * @return bit 1 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Ors() {
        return ((newOrderCrossBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Frequent Trader Id
     *
     * @return bit 2 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4FrequentTraderId() {
        return ((newOrderCrossBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Reserved 8
     *
     * @return bit 3 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Reserved8() {
        return ((newOrderCrossBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Reserved 16
     *
     * @return bit 4 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Reserved16() {
        return ((newOrderCrossBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Reserved 32
     *
     * @return bit 5 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Reserved32() {
        return ((newOrderCrossBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Reserved 64
     *
     * @return bit 6 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Reserved64() {
        return ((newOrderCrossBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Bitfield 4 Reserved 128
     *
     * @return bit 7 of {@link #newOrderCrossBitfield4()}
     */
    public boolean newOrderCrossBitfield4NewOrderCrossBitfield4Reserved128() {
        return ((newOrderCrossBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossBitfield4() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1StrikePrice());
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasStrikePrice()} says it is not on the wire
     */
    public long strikePrice() {
        if (!hasStrikePrice()) {
            throw new IllegalStateException("Strike Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStrikePrice());
    }

    private int offsetOfStrikePrice() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1PutOrCall());
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public char putOrCallRaw() {
        if (!hasPutOrCall()) {
            throw new IllegalStateException("Put Or Call is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPutOrCall()) & 0xFF);
    }

    private int offsetOfPutOrCall() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInstRaw() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1AttributedQuote());
    }

    /**
     * Attributed Quote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Attributed Quote
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public char attributedQuoteRaw() {
        if (!hasAttributedQuote()) {
            throw new IllegalStateException("Attributed Quote is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAttributedQuote()) & 0xFF);
    }

    private int offsetOfAttributedQuote() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1TargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public TextView targetPartyId() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return targetPartyIdView.wrap(buffer, offset + offsetOfTargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public long targetPartyIdRaw() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfTargetPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfTargetPartyId() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfNewOrderCrossBitfields() >= 1L) && (hasNewOrderCrossBitfield1() && newOrderCrossBitfield1NewOrderCrossBitfield1PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #autoMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAutoMatch() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2AutoMatch());
    }

    /**
     * Auto Match
     *
     * @return the value, or null when the protocol declares none for {@link #autoMatchRaw()}
     * @throws IllegalStateException when {@link #hasAutoMatch()} says it is not on the wire
     */
    public AutoMatch autoMatch() {
        return AutoMatch.get(autoMatchRaw());
    }

    /**
     * Auto Match
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAutoMatch()} says it is not on the wire
     */
    public char autoMatchRaw() {
        if (!hasAutoMatch()) {
            throw new IllegalStateException("Auto Match is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAutoMatch()) & 0xFF);
    }

    private int offsetOfAutoMatch() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #autoMatchPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAutoMatchPrice() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2AutoMatchPrice());
    }

    /**
     * Auto Match Price
     *
     * @return the raw integer, the value times ten to the power of AUTO_MATCH_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasAutoMatchPrice()} says it is not on the wire
     */
    public long autoMatchPrice() {
        if (!hasAutoMatchPrice()) {
            throw new IllegalStateException("Auto Match Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAutoMatchPrice());
    }

    private int offsetOfAutoMatchPrice() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0);
    }

    /**
     * Gets whether {@link #lastPriority()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPriority() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2LastPriority());
    }

    /**
     * Last Priority
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasLastPriority()} says it is not on the wire
     */
    public char lastPriority() {
        if (!hasLastPriority()) {
            throw new IllegalStateException("Last Priority is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfLastPriority()) & 0xFF);
    }

    private int offsetOfLastPriority() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2Account());
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasAccount()} says it is not on the wire
     */
    public TextView account() {
        if (!hasAccount()) {
            throw new IllegalStateException("Account is not on the wire");
        }
        return accountView.wrap(buffer, offset + offsetOfAccount());
    }

    private int offsetOfAccount() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2ClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public TextView clearingAccount() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return clearingAccountView.wrap(buffer, offset + offsetOfClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public long clearingAccountRaw() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingAccount()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingAccount() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2RoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public TextView routingFirmId() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return routingFirmIdView.wrap(buffer, offset + offsetOfRoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public long routingFirmIdRaw() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingFirmId() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfNewOrderCrossBitfields() >= 2L) && (hasNewOrderCrossBitfield2() && newOrderCrossBitfield2NewOrderCrossBitfield2ClearingOptionalData());
    }

    /**
     * Clearing Optional Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingOptionalData()} says it is not on the wire
     */
    public TextView clearingOptionalData() {
        if (!hasClearingOptionalData()) {
            throw new IllegalStateException("Clearing Optional Data is not on the wire");
        }
        return clearingOptionalDataView.wrap(buffer, offset + offsetOfClearingOptionalData());
    }

    private int offsetOfClearingOptionalData() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3ClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public TextView clientIdAttr() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return clientIdAttrView.wrap(buffer, offset + offsetOfClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public long clientIdAttrRaw() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClientIdAttr()) & 0xFFFFFFFFL);
    }

    private int offsetOfClientIdAttr() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #equityTradePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradePrice() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradePrice());
    }

    /**
     * Equity Trade Price
     *
     * @return the raw integer, the value times ten to the power of EQUITY_TRADE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasEquityTradePrice()} says it is not on the wire
     */
    public long equityTradePrice() {
        if (!hasEquityTradePrice()) {
            throw new IllegalStateException("Equity Trade Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfEquityTradePrice());
    }

    private int offsetOfEquityTradePrice() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #equityTradeSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradeSize() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradeSize());
    }

    /**
     * Equity Trade Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasEquityTradeSize()} says it is not on the wire
     */
    public long equityTradeSize() {
        if (!hasEquityTradeSize()) {
            throw new IllegalStateException("Equity Trade Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfEquityTradeSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfEquityTradeSize() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #equityTradeVenue()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradeVenue() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquityTradeVenue());
    }

    /**
     * Equity Trade Venue
     *
     * @return the value, or null when the protocol declares none for {@link #equityTradeVenueRaw()}
     * @throws IllegalStateException when {@link #hasEquityTradeVenue()} says it is not on the wire
     */
    public EquityTradeVenue equityTradeVenue() {
        return EquityTradeVenue.get(equityTradeVenueRaw());
    }

    /**
     * Equity Trade Venue
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasEquityTradeVenue()} says it is not on the wire
     */
    public char equityTradeVenueRaw() {
        if (!hasEquityTradeVenue()) {
            throw new IllegalStateException("Equity Trade Venue is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfEquityTradeVenue()) & 0xFF);
    }

    private int offsetOfEquityTradeVenue() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #equityTransactTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTransactTime() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquityTransactTime());
    }

    /**
     * Equity Transact Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasEquityTransactTime()} says it is not on the wire
     */
    public long equityTransactTime() {
        if (!hasEquityTransactTime()) {
            throw new IllegalStateException("Equity Transact Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfEquityTransactTime());
    }

    private int offsetOfEquityTransactTime() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityBuyClearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityBuyClearingFirm() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquityBuyClearingFirm());
    }

    /**
     * Equity Buy Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquityBuyClearingFirm()} says it is not on the wire
     */
    public TextView equityBuyClearingFirm() {
        if (!hasEquityBuyClearingFirm()) {
            throw new IllegalStateException("Equity Buy Clearing Firm is not on the wire");
        }
        return equityBuyClearingFirmView.wrap(buffer, offset + offsetOfEquityBuyClearingFirm());
    }

    /**
     * Equity Buy Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquityBuyClearingFirm()} says it is not on the wire
     */
    public long equityBuyClearingFirmRaw() {
        if (!hasEquityBuyClearingFirm()) {
            throw new IllegalStateException("Equity Buy Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquityBuyClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquityBuyClearingFirm() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #equitySellClearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquitySellClearingFirm() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3EquitySellClearingFirm());
    }

    /**
     * Equity Sell Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquitySellClearingFirm()} says it is not on the wire
     */
    public TextView equitySellClearingFirm() {
        if (!hasEquitySellClearingFirm()) {
            throw new IllegalStateException("Equity Sell Clearing Firm is not on the wire");
        }
        return equitySellClearingFirmView.wrap(buffer, offset + offsetOfEquitySellClearingFirm());
    }

    /**
     * Equity Sell Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquitySellClearingFirm()} says it is not on the wire
     */
    public long equitySellClearingFirmRaw() {
        if (!hasEquitySellClearingFirm()) {
            throw new IllegalStateException("Equity Sell Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquitySellClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquitySellClearingFirm() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfNewOrderCrossBitfields() >= 3L) && (hasNewOrderCrossBitfield3() && newOrderCrossBitfield3NewOrderCrossBitfield3SessionEligibility());
    }

    /**
     * Session Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #sessionEligibilityRaw()}
     * @throws IllegalStateException when {@link #hasSessionEligibility()} says it is not on the wire
     */
    public SessionEligibility sessionEligibility() {
        return SessionEligibility.get(sessionEligibilityRaw());
    }

    /**
     * Session Eligibility
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSessionEligibility()} says it is not on the wire
     */
    public char sessionEligibilityRaw() {
        if (!hasSessionEligibility()) {
            throw new IllegalStateException("Session Eligibility is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSessionEligibility()) & 0xFF);
    }

    private int offsetOfSessionEligibility() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfNewOrderCrossBitfields() >= 4L) && (hasNewOrderCrossBitfield4() && newOrderCrossBitfield4NewOrderCrossBitfield4Compression());
    }

    /**
     * Compression
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Compression
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public char compressionRaw() {
        if (!hasCompression()) {
            throw new IllegalStateException("Compression is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCompression()) & 0xFF);
    }

    private int offsetOfCompression() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ors()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrs() {
        return (numberOfNewOrderCrossBitfields() >= 4L) && (hasNewOrderCrossBitfield4() && newOrderCrossBitfield4NewOrderCrossBitfield4Ors());
    }

    /**
     * Ors
     *
     * @return the value, or null when the protocol declares none for {@link #orsRaw()}
     * @throws IllegalStateException when {@link #hasOrs()} says it is not on the wire
     */
    public Ors ors() {
        return Ors.get(orsRaw());
    }

    /**
     * Ors
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrs()} says it is not on the wire
     */
    public char orsRaw() {
        if (!hasOrs()) {
            throw new IllegalStateException("Ors is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrs()) & 0xFF);
    }

    private int offsetOfOrs() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfNewOrderCrossBitfields() >= 4L) && (hasNewOrderCrossBitfield4() && newOrderCrossBitfield4NewOrderCrossBitfield4FrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public TextView frequentTraderId() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return frequentTraderIdView.wrap(buffer, offset + offsetOfFrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public long frequentTraderIdRaw() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfFrequentTraderId());
    }

    private int offsetOfFrequentTraderId() {
        return 35 + (hasNewOrderCrossBitfield1() ? 1 : 0) + (hasNewOrderCrossBitfield2() ? 1 : 0) + (hasNewOrderCrossBitfield3() ? 1 : 0) + (hasNewOrderCrossBitfield4() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasOrs() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("crossId=").append(crossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossPrioritization crossPrioritization = crossPrioritization();
        if (crossPrioritization == null) {
            builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
        }
        else {
            builder.append(", crossPrioritization=").append(crossPrioritization.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", orderQtyLong=").append(orderQtyLong());
        builder.append(", numberOfNewOrderCrossBitfields=").append(numberOfNewOrderCrossBitfields());
        if (hasNewOrderCrossBitfield1()) {
            builder.append(", newOrderCrossBitfield1=").append(newOrderCrossBitfield1());
        }
        if (hasNewOrderCrossBitfield2()) {
            builder.append(", newOrderCrossBitfield2=").append(newOrderCrossBitfield2());
        }
        if (hasNewOrderCrossBitfield3()) {
            builder.append(", newOrderCrossBitfield3=").append(newOrderCrossBitfield3());
        }
        if (hasNewOrderCrossBitfield4()) {
            builder.append(", newOrderCrossBitfield4=").append(newOrderCrossBitfield4());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasStrikePrice()) {
            builder.append(", strikePrice=").append(strikePrice());
        }
        if (hasPutOrCall()) {
            PutOrCall putOrCall = putOrCall();
            if (putOrCall == null) {
                builder.append(", putOrCall=").append(putOrCallRaw());
            }
            else {
                builder.append(", putOrCall=").append(putOrCall.name());
            }
        }
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
        }
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
            }
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasAutoMatch()) {
            AutoMatch autoMatch = autoMatch();
            if (autoMatch == null) {
                builder.append(", autoMatch=").append(autoMatchRaw());
            }
            else {
                builder.append(", autoMatch=").append(autoMatch.name());
            }
        }
        if (hasAutoMatchPrice()) {
            builder.append(", autoMatchPrice=").append(autoMatchPrice());
        }
        if (hasLastPriority()) {
            builder.append(", lastPriority=").append(lastPriority());
        }
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasClearingOptionalData()) {
            builder.append(", clearingOptionalData=").append(clearingOptionalData());
        }
        if (hasClientIdAttr()) {
            builder.append(", clientIdAttr=").append(clientIdAttr());
        }
        if (hasEquityTradePrice()) {
            builder.append(", equityTradePrice=").append(equityTradePrice());
        }
        if (hasEquityTradeSize()) {
            builder.append(", equityTradeSize=").append(equityTradeSize());
        }
        if (hasEquityTradeVenue()) {
            EquityTradeVenue equityTradeVenue = equityTradeVenue();
            if (equityTradeVenue == null) {
                builder.append(", equityTradeVenue=").append(equityTradeVenueRaw());
            }
            else {
                builder.append(", equityTradeVenue=").append(equityTradeVenue.name());
            }
        }
        if (hasEquityTransactTime()) {
            builder.append(", equityTransactTime=").append(equityTransactTime());
        }
        if (hasEquityBuyClearingFirm()) {
            builder.append(", equityBuyClearingFirm=").append(equityBuyClearingFirm());
        }
        if (hasEquitySellClearingFirm()) {
            builder.append(", equitySellClearingFirm=").append(equitySellClearingFirm());
        }
        if (hasSessionEligibility()) {
            SessionEligibility sessionEligibility = sessionEligibility();
            if (sessionEligibility == null) {
                builder.append(", sessionEligibility=").append(sessionEligibilityRaw());
            }
            else {
                builder.append(", sessionEligibility=").append(sessionEligibility.name());
            }
        }
        if (hasCompression()) {
            Compression compression = compression();
            if (compression == null) {
                builder.append(", compression=").append(compressionRaw());
            }
            else {
                builder.append(", compression=").append(compression.name());
            }
        }
        if (hasOrs()) {
            Ors ors = ors();
            if (ors == null) {
                builder.append(", ors=").append(orsRaw());
            }
            else {
                builder.append(", ors=").append(ors.name());
            }
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
