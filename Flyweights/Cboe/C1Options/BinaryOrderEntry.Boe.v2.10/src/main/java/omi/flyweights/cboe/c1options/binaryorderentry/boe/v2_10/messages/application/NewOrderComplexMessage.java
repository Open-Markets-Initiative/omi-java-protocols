package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.AttributedQuote;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Capacity;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.ComboOrder;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Compression;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityExDestination;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.EquityLegShortSell;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.ExecInst;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.FloorRoutingInst;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.MultiClassSprd;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.OrdType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Ors;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.PriceType;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.SessionEligibility;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.Side;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.StrategyId;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.TiedHedge;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums.TimeInForce;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the NewOrderComplexMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Complex Order message contains the details required to enter an order on a complex instrument created with previously entered New Complex Instrument request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderComplexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Complex Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #orderQtyLong()} starts, from the message's start.
     */
    public static final int ORDER_QTY_LONG_OFFSET = 21;

    /**
     * Where {@link #numberOfNewComplexOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_COMPLEX_ORDER_BITFIELDS_OFFSET = 25;

    /**
     * Where {@link #newComplexOrderBitfield1()} starts, from the message's start.
     */
    public static final int NEW_COMPLEX_ORDER_BITFIELD_1_OFFSET = 26;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderComplexMessage() {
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
        if (hasNewComplexOrderBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexOrderBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexOrderBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexOrderBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexOrderBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewComplexOrderBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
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
        if (hasPriceLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTimeInForce()) {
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
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingInst()) {
            length += 4;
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
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExpireTime()) {
            length += 8;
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
        if (hasTargetPartyId()) {
            length += 4;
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
        if (hasEchoText()) {
            length += 64;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAuctionId()) {
            length += 8;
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
        if (hasDrillThruProtection()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRiskReset()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustomGroupId()) {
            length += 2;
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
        if (hasFrequentTraderId()) {
            length += 6;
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
        if (hasMaxFloor()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDisplayRange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComboOrder()) {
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
        if (hasEquityExDestination()) {
            length += 1;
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
        if (hasFloorDestination()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorRoutingInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMultiClassSprd()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigin()) {
            length += 3;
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
        if (hasPriceType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrategyId()) {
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
        if (hasTiedHedge()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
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
    public short numberOfNewComplexOrderBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_COMPLEX_ORDER_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield1() {
        return numberOfNewComplexOrderBitfields() >= 1L;
    }

    /**
     * BitSet NewComplexOrder byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield1()} says it is not on the wire
     */
    public byte newComplexOrderBitfield1() {
        if (!hasNewComplexOrderBitfield1()) {
            throw new IllegalStateException("New Complex Order Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_COMPLEX_ORDER_BITFIELD_1_OFFSET);
    }

    /**
     * New Complex Order Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1ClearingFirm() {
        return (newComplexOrderBitfield1() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Clearing Account
     *
     * @return bit 1 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1ClearingAccount() {
        return ((newComplexOrderBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Price
     *
     * @return bit 2 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1Price() {
        return ((newComplexOrderBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Ord Type
     *
     * @return bit 3 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1OrdType() {
        return ((newComplexOrderBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Time In Force
     *
     * @return bit 4 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1TimeInForce() {
        return ((newComplexOrderBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Symbol
     *
     * @return bit 5 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1Symbol() {
        return ((newComplexOrderBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Capacity
     *
     * @return bit 6 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1Capacity() {
        return ((newComplexOrderBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 1 Routing Inst
     *
     * @return bit 7 of {@link #newComplexOrderBitfield1()}
     */
    public boolean newComplexOrderBitfield1NewComplexOrderBitfield1RoutingInst() {
        return ((newComplexOrderBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield2() {
        return numberOfNewComplexOrderBitfields() >= 2L;
    }

    /**
     * BitSet NewComplexOrder byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield2()} says it is not on the wire
     */
    public byte newComplexOrderBitfield2() {
        if (!hasNewComplexOrderBitfield2()) {
            throw new IllegalStateException("New Complex Order Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewComplexOrderBitfield2());
    }

    /**
     * New Complex Order Bitfield 2 Account
     *
     * @return bit 0 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2Account() {
        return (newComplexOrderBitfield2() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Prevent Match
     *
     * @return bit 1 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2PreventMatch() {
        return ((newComplexOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Expire Time
     *
     * @return bit 2 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2ExpireTime() {
        return ((newComplexOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Cmta Number
     *
     * @return bit 3 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2CmtaNumber() {
        return ((newComplexOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Target Party Id
     *
     * @return bit 4 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2TargetPartyId() {
        return ((newComplexOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Attributed Quote
     *
     * @return bit 5 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2AttributedQuote() {
        return ((newComplexOrderBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Echo Text
     *
     * @return bit 6 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2EchoText() {
        return ((newComplexOrderBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 2 Auction Id
     *
     * @return bit 7 of {@link #newComplexOrderBitfield2()}
     */
    public boolean newComplexOrderBitfield2NewComplexOrderBitfield2AuctionId() {
        return ((newComplexOrderBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewComplexOrderBitfield2() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield3() {
        return numberOfNewComplexOrderBitfields() >= 3L;
    }

    /**
     * BitSet NewComplexOrder byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield3()} says it is not on the wire
     */
    public byte newComplexOrderBitfield3() {
        if (!hasNewComplexOrderBitfield3()) {
            throw new IllegalStateException("New Complex Order Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewComplexOrderBitfield3());
    }

    /**
     * New Complex Order Bitfield 3 Routing Firm Id
     *
     * @return bit 0 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3RoutingFirmId() {
        return (newComplexOrderBitfield3() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Drill Thru Protection
     *
     * @return bit 1 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3DrillThruProtection() {
        return ((newComplexOrderBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Risk Reset
     *
     * @return bit 2 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3RiskReset() {
        return ((newComplexOrderBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Custom Group Id
     *
     * @return bit 3 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3CustomGroupId() {
        return ((newComplexOrderBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Reserved 16
     *
     * @return bit 4 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3Reserved16() {
        return ((newComplexOrderBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Equity Party Id
     *
     * @return bit 5 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3EquityPartyId() {
        return ((newComplexOrderBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Reserved 64
     *
     * @return bit 6 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3Reserved64() {
        return ((newComplexOrderBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 3 Clearing Optional Data
     *
     * @return bit 7 of {@link #newComplexOrderBitfield3()}
     */
    public boolean newComplexOrderBitfield3NewComplexOrderBitfield3ClearingOptionalData() {
        return ((newComplexOrderBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewComplexOrderBitfield3() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield4() {
        return numberOfNewComplexOrderBitfields() >= 4L;
    }

    /**
     * BitSet NewComplexOrder byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield4()} says it is not on the wire
     */
    public byte newComplexOrderBitfield4() {
        if (!hasNewComplexOrderBitfield4()) {
            throw new IllegalStateException("New Complex Order Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewComplexOrderBitfield4());
    }

    /**
     * New Complex Order Bitfield 4 Client Id Attr
     *
     * @return bit 0 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4ClientIdAttr() {
        return (newComplexOrderBitfield4() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Frequent Trader Id
     *
     * @return bit 1 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4FrequentTraderId() {
        return ((newComplexOrderBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Session Eligibility
     *
     * @return bit 2 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4SessionEligibility() {
        return ((newComplexOrderBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Max Floor
     *
     * @return bit 3 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4MaxFloor() {
        return ((newComplexOrderBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Display Range
     *
     * @return bit 4 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4DisplayRange() {
        return ((newComplexOrderBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Combo Order
     *
     * @return bit 5 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4ComboOrder() {
        return ((newComplexOrderBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Compression
     *
     * @return bit 6 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4Compression() {
        return ((newComplexOrderBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 4 Equity Ex Destination
     *
     * @return bit 7 of {@link #newComplexOrderBitfield4()}
     */
    public boolean newComplexOrderBitfield4NewComplexOrderBitfield4EquityExDestination() {
        return ((newComplexOrderBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewComplexOrderBitfield4() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield5() {
        return numberOfNewComplexOrderBitfields() >= 5L;
    }

    /**
     * BitSet NewComplexOrder byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield5()} says it is not on the wire
     */
    public byte newComplexOrderBitfield5() {
        if (!hasNewComplexOrderBitfield5()) {
            throw new IllegalStateException("New Complex Order Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewComplexOrderBitfield5());
    }

    /**
     * New Complex Order Bitfield 5 Equity Leg Short Sell
     *
     * @return bit 0 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5EquityLegShortSell() {
        return (newComplexOrderBitfield5() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Floor Destination
     *
     * @return bit 1 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5FloorDestination() {
        return ((newComplexOrderBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Floor Routing Inst
     *
     * @return bit 2 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5FloorRoutingInst() {
        return ((newComplexOrderBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Multi Class Sprd
     *
     * @return bit 3 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5MultiClassSprd() {
        return ((newComplexOrderBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Order Origin
     *
     * @return bit 4 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5OrderOrigin() {
        return ((newComplexOrderBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Ors
     *
     * @return bit 5 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5Ors() {
        return ((newComplexOrderBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Price Type
     *
     * @return bit 6 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5PriceType() {
        return ((newComplexOrderBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 5 Strategy Id
     *
     * @return bit 7 of {@link #newComplexOrderBitfield5()}
     */
    public boolean newComplexOrderBitfield5NewComplexOrderBitfield5StrategyId() {
        return ((newComplexOrderBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewComplexOrderBitfield5() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newComplexOrderBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewComplexOrderBitfield6() {
        return numberOfNewComplexOrderBitfields() >= 6L;
    }

    /**
     * BitSet NewComplexOrder byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewComplexOrderBitfield6()} says it is not on the wire
     */
    public byte newComplexOrderBitfield6() {
        if (!hasNewComplexOrderBitfield6()) {
            throw new IllegalStateException("New Complex Order Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewComplexOrderBitfield6());
    }

    /**
     * New Complex Order Bitfield 6 Reserved 1
     *
     * @return bit 0 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved1() {
        return (newComplexOrderBitfield6() & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Exec Inst
     *
     * @return bit 1 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6ExecInst() {
        return ((newComplexOrderBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Tied Hedge
     *
     * @return bit 2 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6TiedHedge() {
        return ((newComplexOrderBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Reserved 8
     *
     * @return bit 3 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved8() {
        return ((newComplexOrderBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Reserved 16
     *
     * @return bit 4 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved16() {
        return ((newComplexOrderBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Reserved 32
     *
     * @return bit 5 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved32() {
        return ((newComplexOrderBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Reserved 64
     *
     * @return bit 6 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved64() {
        return ((newComplexOrderBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * New Complex Order Bitfield 6 Reserved 128
     *
     * @return bit 7 of {@link #newComplexOrderBitfield6()}
     */
    public boolean newComplexOrderBitfield6NewComplexOrderBitfield6Reserved128() {
        return ((newComplexOrderBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewComplexOrderBitfield6() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1ClearingAccount());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1Price());
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     * @throws IllegalStateException when {@link #hasPriceLong()} says it is not on the wire
     */
    public long priceLong() {
        if (!hasPriceLong()) {
            throw new IllegalStateException("Price Long is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPriceLong());
    }

    private int offsetOfPriceLong() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1OrdType());
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public char ordTypeRaw() {
        if (!hasOrdType()) {
            throw new IllegalStateException("Ord Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrdType()) & 0xFF);
    }

    private int offsetOfOrdType() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1TimeInForce());
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public char timeInForceRaw() {
        if (!hasTimeInForce()) {
            throw new IllegalStateException("Time In Force is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTimeInForce()) & 0xFF);
    }

    private int offsetOfTimeInForce() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1Symbol());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfNewComplexOrderBitfields() >= 1L) && (hasNewComplexOrderBitfield1() && newComplexOrderBitfield1NewComplexOrderBitfield1RoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public TextView routingInst() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return routingInstView.wrap(buffer, offset + offsetOfRoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public long routingInstRaw() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingInst()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingInst() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2Account());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2PreventMatch());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2ExpireTime());
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasExpireTime()} says it is not on the wire
     */
    public long expireTime() {
        if (!hasExpireTime()) {
            throw new IllegalStateException("Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfExpireTime());
    }

    private int offsetOfExpireTime() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2CmtaNumber());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2TargetPartyId());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2AttributedQuote());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2EchoText());
    }

    /**
     * Echo Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEchoText()} says it is not on the wire
     */
    public TextView echoText() {
        if (!hasEchoText()) {
            throw new IllegalStateException("Echo Text is not on the wire");
        }
        return echoTextView.wrap(buffer, offset + offsetOfEchoText());
    }

    private int offsetOfEchoText() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfNewComplexOrderBitfields() >= 2L) && (hasNewComplexOrderBitfield2() && newComplexOrderBitfield2NewComplexOrderBitfield2AuctionId());
    }

    /**
     * Auction Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasAuctionId()} says it is not on the wire
     */
    public long auctionId() {
        if (!hasAuctionId()) {
            throw new IllegalStateException("Auction Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAuctionId());
    }

    private int offsetOfAuctionId() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3RoutingFirmId());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #drillThruProtection()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDrillThruProtection() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3DrillThruProtection());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #riskReset()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRiskReset() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3RiskReset());
    }

    /**
     * Risk Reset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRiskReset()} says it is not on the wire
     */
    public TextView riskReset() {
        if (!hasRiskReset()) {
            throw new IllegalStateException("Risk Reset is not on the wire");
        }
        return riskResetView.wrap(buffer, offset + offsetOfRiskReset());
    }

    /**
     * Risk Reset
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRiskReset()} says it is not on the wire
     */
    public long riskResetRaw() {
        if (!hasRiskReset()) {
            throw new IllegalStateException("Risk Reset is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfRiskReset());
    }

    private int offsetOfRiskReset() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0);
    }

    /**
     * Gets whether {@link #customGroupId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustomGroupId() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3CustomGroupId());
    }

    /**
     * Custom Group Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCustomGroupId()} says it is not on the wire
     */
    public int customGroupId() {
        if (!hasCustomGroupId()) {
            throw new IllegalStateException("Custom Group Id is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfCustomGroupId()) & 0xFFFF;
    }

    private int offsetOfCustomGroupId() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3EquityPartyId());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfNewComplexOrderBitfields() >= 3L) && (hasNewComplexOrderBitfield3() && newComplexOrderBitfield3NewComplexOrderBitfield3ClearingOptionalData());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4ClientIdAttr());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4FrequentTraderId());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4SessionEligibility());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4MaxFloor());
    }

    /**
     * Max Floor
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaxFloor()} says it is not on the wire
     */
    public long maxFloor() {
        if (!hasMaxFloor()) {
            throw new IllegalStateException("Max Floor is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaxFloor()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaxFloor() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #displayRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayRange() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4DisplayRange());
    }

    /**
     * Display Range
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDisplayRange()} says it is not on the wire
     */
    public long displayRange() {
        if (!hasDisplayRange()) {
            throw new IllegalStateException("Display Range is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDisplayRange()) & 0xFFFFFFFFL;
    }

    private int offsetOfDisplayRange() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4ComboOrder());
    }

    /**
     * Combo Order
     *
     * @return the value, or null when the protocol declares none for {@link #comboOrderRaw()}
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public ComboOrder comboOrder() {
        return ComboOrder.get(comboOrderRaw());
    }

    /**
     * Combo Order
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public char comboOrderRaw() {
        if (!hasComboOrder()) {
            throw new IllegalStateException("Combo Order is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfComboOrder()) & 0xFF);
    }

    private int offsetOfComboOrder() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4Compression());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityExDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityExDestination() {
        return (numberOfNewComplexOrderBitfields() >= 4L) && (hasNewComplexOrderBitfield4() && newComplexOrderBitfield4NewComplexOrderBitfield4EquityExDestination());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityLegShortSell()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityLegShortSell() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5EquityLegShortSell());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5FloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public TextView floorDestination() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return floorDestinationView.wrap(buffer, offset + offsetOfFloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public long floorDestinationRaw() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfFloorDestination()) & 0xFFFFFFFFL);
    }

    private int offsetOfFloorDestination() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5FloorRoutingInst());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value, or null when the protocol declares none for {@link #floorRoutingInstRaw()}
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public FloorRoutingInst floorRoutingInst() {
        return FloorRoutingInst.get(floorRoutingInstRaw());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public char floorRoutingInstRaw() {
        if (!hasFloorRoutingInst()) {
            throw new IllegalStateException("Floor Routing Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfFloorRoutingInst()) & 0xFF);
    }

    private int offsetOfFloorRoutingInst() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5MultiClassSprd());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value, or null when the protocol declares none for {@link #multiClassSprdRaw()}
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public MultiClassSprd multiClassSprd() {
        return MultiClassSprd.get(multiClassSprdRaw());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public char multiClassSprdRaw() {
        if (!hasMultiClassSprd()) {
            throw new IllegalStateException("Multi Class Sprd is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMultiClassSprd()) & 0xFF);
    }

    private int offsetOfMultiClassSprd() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5OrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public TextView orderOrigin() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return orderOriginView.wrap(buffer, offset + offsetOfOrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public long orderOriginRaw() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfOrderOrigin());
    }

    private int offsetOfOrderOrigin() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ors()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrs() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5Ors());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5PriceType());
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public char priceTypeRaw() {
        if (!hasPriceType()) {
            throw new IllegalStateException("Price Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPriceType()) & 0xFF);
    }

    private int offsetOfPriceType() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfNewComplexOrderBitfields() >= 5L) && (hasNewComplexOrderBitfield5() && newComplexOrderBitfield5NewComplexOrderBitfield5StrategyId());
    }

    /**
     * Strategy Id
     *
     * @return the value, or null when the protocol declares none for {@link #strategyIdRaw()}
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public StrategyId strategyId() {
        return StrategyId.get(strategyIdRaw());
    }

    /**
     * Strategy Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public char strategyIdRaw() {
        if (!hasStrategyId()) {
            throw new IllegalStateException("Strategy Id is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfStrategyId()) & 0xFF);
    }

    private int offsetOfStrategyId() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfNewComplexOrderBitfields() >= 6L) && (hasNewComplexOrderBitfield6() && newComplexOrderBitfield6NewComplexOrderBitfield6ExecInst());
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
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tiedHedge()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTiedHedge() {
        return (numberOfNewComplexOrderBitfields() >= 6L) && (hasNewComplexOrderBitfield6() && newComplexOrderBitfield6NewComplexOrderBitfield6TiedHedge());
    }

    /**
     * Tied Hedge
     *
     * @return the value, or null when the protocol declares none for {@link #tiedHedgeRaw()}
     * @throws IllegalStateException when {@link #hasTiedHedge()} says it is not on the wire
     */
    public TiedHedge tiedHedge() {
        return TiedHedge.get(tiedHedgeRaw());
    }

    /**
     * Tied Hedge
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTiedHedge()} says it is not on the wire
     */
    public char tiedHedgeRaw() {
        if (!hasTiedHedge()) {
            throw new IllegalStateException("Tied Hedge is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTiedHedge()) & 0xFF);
    }

    private int offsetOfTiedHedge() {
        return 26 + (hasNewComplexOrderBitfield1() ? 1 : 0) + (hasNewComplexOrderBitfield2() ? 1 : 0) + (hasNewComplexOrderBitfield3() ? 1 : 0) + (hasNewComplexOrderBitfield4() ? 1 : 0) + (hasNewComplexOrderBitfield5() ? 1 : 0) + (hasNewComplexOrderBitfield6() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasRiskReset() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDisplayRange() ? 4 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasEquityExDestination() ? 1 : 0) + (hasEquityLegShortSell() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasExecInst() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQtyLong=").append(orderQtyLong());
        builder.append(", numberOfNewComplexOrderBitfields=").append(numberOfNewComplexOrderBitfields());
        if (hasNewComplexOrderBitfield1()) {
            builder.append(", newComplexOrderBitfield1=").append(newComplexOrderBitfield1());
        }
        if (hasNewComplexOrderBitfield2()) {
            builder.append(", newComplexOrderBitfield2=").append(newComplexOrderBitfield2());
        }
        if (hasNewComplexOrderBitfield3()) {
            builder.append(", newComplexOrderBitfield3=").append(newComplexOrderBitfield3());
        }
        if (hasNewComplexOrderBitfield4()) {
            builder.append(", newComplexOrderBitfield4=").append(newComplexOrderBitfield4());
        }
        if (hasNewComplexOrderBitfield5()) {
            builder.append(", newComplexOrderBitfield5=").append(newComplexOrderBitfield5());
        }
        if (hasNewComplexOrderBitfield6()) {
            builder.append(", newComplexOrderBitfield6=").append(newComplexOrderBitfield6());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasPriceLong()) {
            builder.append(", priceLong=").append(priceLong());
        }
        if (hasOrdType()) {
            OrdType ordType = ordType();
            if (ordType == null) {
                builder.append(", ordType=").append(ordTypeRaw());
            }
            else {
                builder.append(", ordType=").append(ordType.name());
            }
        }
        if (hasTimeInForce()) {
            TimeInForce timeInForce = timeInForce();
            if (timeInForce == null) {
                builder.append(", timeInForce=").append(timeInForceRaw());
            }
            else {
                builder.append(", timeInForce=").append(timeInForce.name());
            }
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
        }
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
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
        if (hasEchoText()) {
            builder.append(", echoText=").append(echoText());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasDrillThruProtection()) {
            builder.append(", drillThruProtection=").append(drillThruProtection());
        }
        if (hasRiskReset()) {
            builder.append(", riskReset=").append(riskReset());
        }
        if (hasCustomGroupId()) {
            builder.append(", customGroupId=").append(customGroupId());
        }
        if (hasEquityPartyId()) {
            builder.append(", equityPartyId=").append(equityPartyId());
        }
        if (hasClearingOptionalData()) {
            builder.append(", clearingOptionalData=").append(clearingOptionalData());
        }
        if (hasClientIdAttr()) {
            builder.append(", clientIdAttr=").append(clientIdAttr());
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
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
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
        }
        if (hasDisplayRange()) {
            builder.append(", displayRange=").append(displayRange());
        }
        if (hasComboOrder()) {
            ComboOrder comboOrder = comboOrder();
            if (comboOrder == null) {
                builder.append(", comboOrder=").append(comboOrderRaw());
            }
            else {
                builder.append(", comboOrder=").append(comboOrder.name());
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
        if (hasEquityExDestination()) {
            EquityExDestination equityExDestination = equityExDestination();
            if (equityExDestination == null) {
                builder.append(", equityExDestination=").append(equityExDestinationRaw());
            }
            else {
                builder.append(", equityExDestination=").append(equityExDestination.name());
            }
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
        if (hasFloorDestination()) {
            builder.append(", floorDestination=").append(floorDestination());
        }
        if (hasFloorRoutingInst()) {
            FloorRoutingInst floorRoutingInst = floorRoutingInst();
            if (floorRoutingInst == null) {
                builder.append(", floorRoutingInst=").append(floorRoutingInstRaw());
            }
            else {
                builder.append(", floorRoutingInst=").append(floorRoutingInst.name());
            }
        }
        if (hasMultiClassSprd()) {
            MultiClassSprd multiClassSprd = multiClassSprd();
            if (multiClassSprd == null) {
                builder.append(", multiClassSprd=").append(multiClassSprdRaw());
            }
            else {
                builder.append(", multiClassSprd=").append(multiClassSprd.name());
            }
        }
        if (hasOrderOrigin()) {
            builder.append(", orderOrigin=").append(orderOrigin());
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
        if (hasPriceType()) {
            PriceType priceType = priceType();
            if (priceType == null) {
                builder.append(", priceType=").append(priceTypeRaw());
            }
            else {
                builder.append(", priceType=").append(priceType.name());
            }
        }
        if (hasStrategyId()) {
            StrategyId strategyId = strategyId();
            if (strategyId == null) {
                builder.append(", strategyId=").append(strategyIdRaw());
            }
            else {
                builder.append(", strategyId=").append(strategyId.name());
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
        if (hasTiedHedge()) {
            TiedHedge tiedHedge = tiedHedge();
            if (tiedHedge == null) {
                builder.append(", tiedHedge=").append(tiedHedgeRaw());
            }
            else {
                builder.append(", tiedHedge=").append(tiedHedge.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
