package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.AttributedQuote;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.AutoMatch;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Compression;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.CrossPrioritization;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.CrossType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityExDestination;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityLegShortSell;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityTradeVenue;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.ExecInst;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Ors;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.SessionEligibility;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the NewOrderCrossMultilegMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Order Cross Multileg message contains the details for both the agency (initiating) and contra side(s) of a cross order (such as an AIM order).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossMultilegMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Multileg Message";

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
     * Where {@link #numberOfNewOrderCrossMultilegBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_ORDER_CROSS_MULTILEG_BITFIELDS_OFFSET = 34;

    /**
     * Where {@link #newOrderCrossMultilegBitfield1()} starts, from the message's start.
     */
    public static final int NEW_ORDER_CROSS_MULTILEG_BITFIELD_1_OFFSET = 35;

    /**
     * The decimal places of {@link #autoMatchPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUTO_MATCH_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #equityTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUITY_TRADE_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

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

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossMultilegMessage() {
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
        if (hasNewOrderCrossMultilegBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossMultilegBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossMultilegBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossMultilegBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderCrossMultilegBitfield5()) {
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
        if (hasEquityPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityLegShortSell()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDrillThruProtection()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityExDestination()) {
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
    public short numberOfNewOrderCrossMultilegBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_ORDER_CROSS_MULTILEG_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newOrderCrossMultilegBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossMultilegBitfield1() {
        return numberOfNewOrderCrossMultilegBitfields() >= 1L;
    }

    /**
     * BitSet NewOrderCrossMultileg byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossMultilegBitfield1()} says it is not on the wire
     */
    public byte newOrderCrossMultilegBitfield1() {
        if (!hasNewOrderCrossMultilegBitfield1()) {
            throw new IllegalStateException("New Order Cross Multileg Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_ORDER_CROSS_MULTILEG_BITFIELD_1_OFFSET);
    }

    /**
     * New Order Cross Multileg Bitfield 1 Symbol
     *
     * @return bit 0 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1Symbol() {
        return (newOrderCrossMultilegBitfield1() & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Reserved 2
     *
     * @return bit 1 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1Reserved2() {
        return ((newOrderCrossMultilegBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Reserved 4
     *
     * @return bit 2 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1Reserved4() {
        return ((newOrderCrossMultilegBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Reserved 8
     *
     * @return bit 3 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1Reserved8() {
        return ((newOrderCrossMultilegBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Exec Inst
     *
     * @return bit 4 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1ExecInst() {
        return ((newOrderCrossMultilegBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Attributed Quote
     *
     * @return bit 5 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1AttributedQuote() {
        return ((newOrderCrossMultilegBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Target Party Id
     *
     * @return bit 6 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1TargetPartyId() {
        return ((newOrderCrossMultilegBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 1 Prevent Match
     *
     * @return bit 7 of {@link #newOrderCrossMultilegBitfield1()}
     */
    public boolean newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1PreventMatch() {
        return ((newOrderCrossMultilegBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #newOrderCrossMultilegBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossMultilegBitfield2() {
        return numberOfNewOrderCrossMultilegBitfields() >= 2L;
    }

    /**
     * BitSet NewOrderCrossMultileg byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossMultilegBitfield2()} says it is not on the wire
     */
    public byte newOrderCrossMultilegBitfield2() {
        if (!hasNewOrderCrossMultilegBitfield2()) {
            throw new IllegalStateException("New Order Cross Multileg Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossMultilegBitfield2());
    }

    /**
     * New Order Cross Multileg Bitfield 2 Auto Match
     *
     * @return bit 0 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2AutoMatch() {
        return (newOrderCrossMultilegBitfield2() & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Auto Match Price
     *
     * @return bit 1 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2AutoMatchPrice() {
        return ((newOrderCrossMultilegBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Last Priority
     *
     * @return bit 2 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2LastPriority() {
        return ((newOrderCrossMultilegBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Account
     *
     * @return bit 3 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2Account() {
        return ((newOrderCrossMultilegBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Cmta Number
     *
     * @return bit 4 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2CmtaNumber() {
        return ((newOrderCrossMultilegBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Clearing Account
     *
     * @return bit 5 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2ClearingAccount() {
        return ((newOrderCrossMultilegBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Routing Firm Id
     *
     * @return bit 6 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2RoutingFirmId() {
        return ((newOrderCrossMultilegBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 2 Clearing Optional Data
     *
     * @return bit 7 of {@link #newOrderCrossMultilegBitfield2()}
     */
    public boolean newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2ClearingOptionalData() {
        return ((newOrderCrossMultilegBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossMultilegBitfield2() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderCrossMultilegBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossMultilegBitfield3() {
        return numberOfNewOrderCrossMultilegBitfields() >= 3L;
    }

    /**
     * BitSet NewOrderCrossMultileg byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossMultilegBitfield3()} says it is not on the wire
     */
    public byte newOrderCrossMultilegBitfield3() {
        if (!hasNewOrderCrossMultilegBitfield3()) {
            throw new IllegalStateException("New Order Cross Multileg Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossMultilegBitfield3());
    }

    /**
     * New Order Cross Multileg Bitfield 3 Client Id Attr
     *
     * @return bit 0 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3ClientIdAttr() {
        return (newOrderCrossMultilegBitfield3() & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Trade Price
     *
     * @return bit 1 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradePrice() {
        return ((newOrderCrossMultilegBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Trade Size
     *
     * @return bit 2 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradeSize() {
        return ((newOrderCrossMultilegBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Trade Venue
     *
     * @return bit 3 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradeVenue() {
        return ((newOrderCrossMultilegBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Transact Time
     *
     * @return bit 4 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTransactTime() {
        return ((newOrderCrossMultilegBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Buy Clearing Firm
     *
     * @return bit 5 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityBuyClearingFirm() {
        return ((newOrderCrossMultilegBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Equity Sell Clearing Firm
     *
     * @return bit 6 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquitySellClearingFirm() {
        return ((newOrderCrossMultilegBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 3 Session Eligibility
     *
     * @return bit 7 of {@link #newOrderCrossMultilegBitfield3()}
     */
    public boolean newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3SessionEligibility() {
        return ((newOrderCrossMultilegBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossMultilegBitfield3() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderCrossMultilegBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossMultilegBitfield4() {
        return numberOfNewOrderCrossMultilegBitfields() >= 4L;
    }

    /**
     * BitSet NewOrderCrossMultileg byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossMultilegBitfield4()} says it is not on the wire
     */
    public byte newOrderCrossMultilegBitfield4() {
        if (!hasNewOrderCrossMultilegBitfield4()) {
            throw new IllegalStateException("New Order Cross Multileg Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossMultilegBitfield4());
    }

    /**
     * New Order Cross Multileg Bitfield 4 Equity Party Id
     *
     * @return bit 0 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityPartyId() {
        return (newOrderCrossMultilegBitfield4() & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Equity Leg Short Sell
     *
     * @return bit 1 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityLegShortSell() {
        return ((newOrderCrossMultilegBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Reserved 4
     *
     * @return bit 2 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4Reserved4() {
        return ((newOrderCrossMultilegBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Reserved 8
     *
     * @return bit 3 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4Reserved8() {
        return ((newOrderCrossMultilegBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Drill Thru Protection
     *
     * @return bit 4 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4DrillThruProtection() {
        return ((newOrderCrossMultilegBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Reserved 32
     *
     * @return bit 5 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4Reserved32() {
        return ((newOrderCrossMultilegBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Equity Ex Destination
     *
     * @return bit 6 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityExDestination() {
        return ((newOrderCrossMultilegBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 4 Compression
     *
     * @return bit 7 of {@link #newOrderCrossMultilegBitfield4()}
     */
    public boolean newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4Compression() {
        return ((newOrderCrossMultilegBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossMultilegBitfield4() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderCrossMultilegBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderCrossMultilegBitfield5() {
        return numberOfNewOrderCrossMultilegBitfields() >= 5L;
    }

    /**
     * BitSet NewOrderCrossMultileg byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderCrossMultilegBitfield5()} says it is not on the wire
     */
    public byte newOrderCrossMultilegBitfield5() {
        if (!hasNewOrderCrossMultilegBitfield5()) {
            throw new IllegalStateException("New Order Cross Multileg Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderCrossMultilegBitfield5());
    }

    /**
     * New Order Cross Multileg Bitfield 5 Ors
     *
     * @return bit 0 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Ors() {
        return (newOrderCrossMultilegBitfield5() & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Frequent Trader Id
     *
     * @return bit 1 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5FrequentTraderId() {
        return ((newOrderCrossMultilegBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 4
     *
     * @return bit 2 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved4() {
        return ((newOrderCrossMultilegBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 8
     *
     * @return bit 3 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved8() {
        return ((newOrderCrossMultilegBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 16
     *
     * @return bit 4 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved16() {
        return ((newOrderCrossMultilegBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 32
     *
     * @return bit 5 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved32() {
        return ((newOrderCrossMultilegBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 64
     *
     * @return bit 6 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved64() {
        return ((newOrderCrossMultilegBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Cross Multileg Bitfield 5 Reserved 128
     *
     * @return bit 7 of {@link #newOrderCrossMultilegBitfield5()}
     */
    public boolean newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Reserved128() {
        return ((newOrderCrossMultilegBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderCrossMultilegBitfield5() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 1L) && (hasNewOrderCrossMultilegBitfield1() && newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1Symbol());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 1L) && (hasNewOrderCrossMultilegBitfield1() && newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1ExecInst());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 1L) && (hasNewOrderCrossMultilegBitfield1() && newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1AttributedQuote());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 1L) && (hasNewOrderCrossMultilegBitfield1() && newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1TargetPartyId());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 1L) && (hasNewOrderCrossMultilegBitfield1() && newOrderCrossMultilegBitfield1NewOrderCrossMultilegBitfield1PreventMatch());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #autoMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAutoMatch() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2AutoMatch());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #autoMatchPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAutoMatchPrice() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2AutoMatchPrice());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0);
    }

    /**
     * Gets whether {@link #lastPriority()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPriority() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2LastPriority());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2Account());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2CmtaNumber());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2ClearingAccount());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2RoutingFirmId());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 2L) && (hasNewOrderCrossMultilegBitfield2() && newOrderCrossMultilegBitfield2NewOrderCrossMultilegBitfield2ClearingOptionalData());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3ClientIdAttr());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #equityTradePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradePrice() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradePrice());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #equityTradeSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradeSize() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradeSize());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #equityTradeVenue()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTradeVenue() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTradeVenue());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #equityTransactTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityTransactTime() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityTransactTime());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityBuyClearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityBuyClearingFirm() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquityBuyClearingFirm());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #equitySellClearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquitySellClearingFirm() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3EquitySellClearingFirm());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 3L) && (hasNewOrderCrossMultilegBitfield3() && newOrderCrossMultilegBitfield3NewOrderCrossMultilegBitfield3SessionEligibility());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 4L) && (hasNewOrderCrossMultilegBitfield4() && newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public TextView equityPartyId() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return equityPartyIdView.wrap(buffer, offset + offsetOfEquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public long equityPartyIdRaw() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquityPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquityPartyId() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityLegShortSell()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityLegShortSell() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 4L) && (hasNewOrderCrossMultilegBitfield4() && newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityLegShortSell());
    }

    /**
     * Equity Leg Short Sell
     *
     * @return the value, or null when the protocol declares none for {@link #equityLegShortSellRaw()}
     * @throws IllegalStateException when {@link #hasEquityLegShortSell()} says it is not on the wire
     */
    public EquityLegShortSell equityLegShortSell() {
        return EquityLegShortSell.get(equityLegShortSellRaw());
    }

    /**
     * Equity Leg Short Sell
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasEquityLegShortSell()} says it is not on the wire
     */
    public char equityLegShortSellRaw() {
        if (!hasEquityLegShortSell()) {
            throw new IllegalStateException("Equity Leg Short Sell is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfEquityLegShortSell()) & 0xFF);
    }

    private int offsetOfEquityLegShortSell() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #drillThruProtection()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDrillThruProtection() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 4L) && (hasNewOrderCrossMultilegBitfield4() && newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4DrillThruProtection());
    }

    /**
     * Drill Thru Protection
     *
     * @return the raw integer, the value times ten to the power of DRILL_THRU_PROTECTION_DECIMALS
     * @throws IllegalStateException when {@link #hasDrillThruProtection()} says it is not on the wire
     */
    public long drillThruProtection() {
        if (!hasDrillThruProtection()) {
            throw new IllegalStateException("Drill Thru Protection is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDrillThruProtection());
    }

    private int offsetOfDrillThruProtection() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasEquityLegShortSell() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityExDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityExDestination() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 4L) && (hasNewOrderCrossMultilegBitfield4() && newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4EquityExDestination());
    }

    /**
     * Equity Ex Destination
     *
     * @return the value, or null when the protocol declares none for {@link #equityExDestinationRaw()}
     * @throws IllegalStateException when {@link #hasEquityExDestination()} says it is not on the wire
     */
    public EquityExDestination equityExDestination() {
        return EquityExDestination.get(equityExDestinationRaw());
    }

    /**
     * Equity Ex Destination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasEquityExDestination()} says it is not on the wire
     */
    public char equityExDestinationRaw() {
        if (!hasEquityExDestination()) {
            throw new IllegalStateException("Equity Ex Destination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfEquityExDestination()) & 0xFF);
    }

    private int offsetOfEquityExDestination() {
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 4L) && (hasNewOrderCrossMultilegBitfield4() && newOrderCrossMultilegBitfield4NewOrderCrossMultilegBitfield4Compression());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ors()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrs() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 5L) && (hasNewOrderCrossMultilegBitfield5() && newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5Ors());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfNewOrderCrossMultilegBitfields() >= 5L) && (hasNewOrderCrossMultilegBitfield5() && newOrderCrossMultilegBitfield5NewOrderCrossMultilegBitfield5FrequentTraderId());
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
        return 35 + (hasNewOrderCrossMultilegBitfield1() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield2() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield3() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield4() ? 1 : 0) + (hasNewOrderCrossMultilegBitfield5() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasAutoMatch() ? 1 : 0) + (hasAutoMatchPrice() ? 8 : 0) + (hasLastPriority() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasEquityTradePrice() ? 8 : 0) + (hasEquityTradeSize() ? 4 : 0) + (hasEquityTradeVenue() ? 1 : 0) + (hasEquityTransactTime() ? 8 : 0) + (hasEquityBuyClearingFirm() ? 4 : 0) + (hasEquitySellClearingFirm() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasOrs() ? 1 : 0);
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
        builder.append(", numberOfNewOrderCrossMultilegBitfields=").append(numberOfNewOrderCrossMultilegBitfields());
        if (hasNewOrderCrossMultilegBitfield1()) {
            builder.append(", newOrderCrossMultilegBitfield1=").append(newOrderCrossMultilegBitfield1());
        }
        if (hasNewOrderCrossMultilegBitfield2()) {
            builder.append(", newOrderCrossMultilegBitfield2=").append(newOrderCrossMultilegBitfield2());
        }
        if (hasNewOrderCrossMultilegBitfield3()) {
            builder.append(", newOrderCrossMultilegBitfield3=").append(newOrderCrossMultilegBitfield3());
        }
        if (hasNewOrderCrossMultilegBitfield4()) {
            builder.append(", newOrderCrossMultilegBitfield4=").append(newOrderCrossMultilegBitfield4());
        }
        if (hasNewOrderCrossMultilegBitfield5()) {
            builder.append(", newOrderCrossMultilegBitfield5=").append(newOrderCrossMultilegBitfield5());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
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
        if (hasEquityPartyId()) {
            builder.append(", equityPartyId=").append(equityPartyId());
        }
        if (hasEquityLegShortSell()) {
            EquityLegShortSell equityLegShortSell = equityLegShortSell();
            if (equityLegShortSell == null) {
                builder.append(", equityLegShortSell=").append(equityLegShortSellRaw());
            }
            else {
                builder.append(", equityLegShortSell=").append(equityLegShortSell.name());
            }
        }
        if (hasDrillThruProtection()) {
            builder.append(", drillThruProtection=").append(drillThruProtection());
        }
        if (hasEquityExDestination()) {
            EquityExDestination equityExDestination = equityExDestination();
            if (equityExDestination == null) {
                builder.append(", equityExDestination=").append(equityExDestinationRaw());
            }
            else {
                builder.append(", equityExDestination=").append(equityExDestination.name());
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
