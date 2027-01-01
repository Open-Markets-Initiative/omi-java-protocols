package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.FloorRoutingInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Held;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Ors;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the NewOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * New Order Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Message";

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
     * Where {@link #numberOfNewOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_ORDER_BITFIELDS_OFFSET = 25;

    /**
     * Where {@link #newOrderBitfield1()} starts, from the message's start.
     */
    public static final int NEW_ORDER_BITFIELD_1_OFFSET = 26;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderMessage() {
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
        if (hasNewOrderBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasNewOrderBitfield11()) {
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
        if (hasExecInst()) {
            length += 1;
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
        if (hasMinQty()) {
            length += 4;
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
        if (hasDisplayIndicator()) {
            length += 1;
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
        if (hasRiskReset()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOpenClose()) {
            length += 1;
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
        if (hasSessionEligibility()) {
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
        if (hasDisplayRange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutStrategy()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRouteDeliveryMethod()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExDestination()) {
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
        if (hasCustomGroupId()) {
            length += 2;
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
        if (hasCompression()) {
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
        if (hasHeld()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol (@) and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived, persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     */
    public long orderQtyLong() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfNewOrderBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_NEW_ORDER_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #newOrderBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield1() {
        return numberOfNewOrderBitfields() >= 1L;
    }

    /**
     * BitSet NewOrder byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield1()} says it is not on the wire
     */
    public byte newOrderBitfield1() {
        if (!hasNewOrderBitfield1()) {
            throw new IllegalStateException("New Order Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + NEW_ORDER_BITFIELD_1_OFFSET);
    }

    /**
     * New Order Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1ClearingFirm() {
        return (newOrderBitfield1() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Clearing Account
     *
     * @return bit 1 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1ClearingAccount() {
        return ((newOrderBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Price
     *
     * @return bit 2 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1Price() {
        return ((newOrderBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1ExecInst() {
        return ((newOrderBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1OrdType() {
        return ((newOrderBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1TimeInForce() {
        return ((newOrderBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1MinQty() {
        return ((newOrderBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 1 Max Floor
     *
     * @return bit 7 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1MaxFloor() {
        return ((newOrderBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #newOrderBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield2() {
        return numberOfNewOrderBitfields() >= 2L;
    }

    /**
     * BitSet NewOrder byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield2()} says it is not on the wire
     */
    public byte newOrderBitfield2() {
        if (!hasNewOrderBitfield2()) {
            throw new IllegalStateException("New Order Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield2());
    }

    /**
     * New Order Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Symbol() {
        return (newOrderBitfield2() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2SymbolSfx() {
        return ((newOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Currency
     *
     * @return bit 2 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Currency() {
        return ((newOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2IdSource() {
        return ((newOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2SecurityId() {
        return ((newOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2SecurityExchange() {
        return ((newOrderBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Capacity() {
        return ((newOrderBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Routing Inst
     *
     * @return bit 7 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2RoutingInst() {
        return ((newOrderBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield2() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield3() {
        return numberOfNewOrderBitfields() >= 3L;
    }

    /**
     * BitSet NewOrder byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield3()} says it is not on the wire
     */
    public byte newOrderBitfield3() {
        if (!hasNewOrderBitfield3()) {
            throw new IllegalStateException("New Order Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield3());
    }

    /**
     * New Order Bitfield 3 Account
     *
     * @return bit 0 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Account() {
        return (newOrderBitfield3() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Display Indicator
     *
     * @return bit 1 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3DisplayIndicator() {
        return ((newOrderBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Reserved
     *
     * @return bit 2 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved() {
        return ((newOrderBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Discretion Amount
     *
     * @return bit 3 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3DiscretionAmount() {
        return ((newOrderBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Peg Difference
     *
     * @return bit 4 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3PegDifference() {
        return ((newOrderBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Prevent Match
     *
     * @return bit 5 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3PreventMatch() {
        return ((newOrderBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Locate Reqd
     *
     * @return bit 6 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3LocateReqd() {
        return ((newOrderBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Expire Time
     *
     * @return bit 7 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3ExpireTime() {
        return ((newOrderBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield3() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield4() {
        return numberOfNewOrderBitfields() >= 4L;
    }

    /**
     * BitSet NewOrder byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield4()} says it is not on the wire
     */
    public byte newOrderBitfield4() {
        if (!hasNewOrderBitfield4()) {
            throw new IllegalStateException("New Order Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield4());
    }

    /**
     * New Order Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4MaturityDate() {
        return (newOrderBitfield4() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4StrikePrice() {
        return ((newOrderBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4PutOrCall() {
        return ((newOrderBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Risk Reset
     *
     * @return bit 3 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4RiskReset() {
        return ((newOrderBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Open Close
     *
     * @return bit 4 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4OpenClose() {
        return ((newOrderBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Cmta Number
     *
     * @return bit 5 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4CmtaNumber() {
        return ((newOrderBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Target Party Id
     *
     * @return bit 6 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4TargetPartyId() {
        return ((newOrderBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Reserved
     *
     * @return bit 7 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4Reserved() {
        return ((newOrderBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield4() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield5() {
        return numberOfNewOrderBitfields() >= 5L;
    }

    /**
     * BitSet NewOrder byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield5()} says it is not on the wire
     */
    public byte newOrderBitfield5() {
        if (!hasNewOrderBitfield5()) {
            throw new IllegalStateException("New Order Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield5());
    }

    /**
     * New Order Bitfield 5 Session Eligibility
     *
     * @return bit 0 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5SessionEligibility() {
        return (newOrderBitfield5() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Attributed Quote
     *
     * @return bit 1 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5AttributedQuote() {
        return ((newOrderBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Booking Type
     *
     * @return bit 2 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5BookingType() {
        return ((newOrderBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Ext Exec Inst
     *
     * @return bit 3 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5ExtExecInst() {
        return ((newOrderBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Client Id Attr
     *
     * @return bit 4 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5ClientIdAttr() {
        return ((newOrderBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Investor Id
     *
     * @return bit 5 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5InvestorId() {
        return ((newOrderBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Executor Id
     *
     * @return bit 6 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5ExecutorId() {
        return ((newOrderBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Order Origination
     *
     * @return bit 7 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5OrderOrigination() {
        return ((newOrderBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield5() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield6() {
        return numberOfNewOrderBitfields() >= 6L;
    }

    /**
     * BitSet NewOrder byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield6()} says it is not on the wire
     */
    public byte newOrderBitfield6() {
        if (!hasNewOrderBitfield6()) {
            throw new IllegalStateException("New Order Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield6());
    }

    /**
     * New Order Bitfield 6 Display Range
     *
     * @return bit 0 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6DisplayRange() {
        return (newOrderBitfield6() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Stop Px
     *
     * @return bit 1 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6StopPx() {
        return ((newOrderBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Rout Strategy
     *
     * @return bit 2 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6RoutStrategy() {
        return ((newOrderBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Route Delivery Method
     *
     * @return bit 3 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6RouteDeliveryMethod() {
        return ((newOrderBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Ex Destination
     *
     * @return bit 4 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6ExDestination() {
        return ((newOrderBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Echo Text
     *
     * @return bit 5 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6EchoText() {
        return ((newOrderBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Auction Id
     *
     * @return bit 6 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6AuctionId() {
        return ((newOrderBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Routing Firm Id
     *
     * @return bit 7 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6RoutingFirmId() {
        return ((newOrderBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield6() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield7() {
        return numberOfNewOrderBitfields() >= 7L;
    }

    /**
     * BitSet NewOrder byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield7()} says it is not on the wire
     */
    public byte newOrderBitfield7() {
        if (!hasNewOrderBitfield7()) {
            throw new IllegalStateException("New Order Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield7());
    }

    /**
     * New Order Bitfield 7 Algorithmic Indicator
     *
     * @return bit 0 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7AlgorithmicIndicator() {
        return (newOrderBitfield7() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Custom Group Id
     *
     * @return bit 1 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7CustomGroupId() {
        return ((newOrderBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Client Qualified Role
     *
     * @return bit 2 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7ClientQualifiedRole() {
        return ((newOrderBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Investor Qualified Role
     *
     * @return bit 3 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7InvestorQualifiedRole() {
        return ((newOrderBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Executor Qualified Role
     *
     * @return bit 4 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7ExecutorQualifiedRole() {
        return ((newOrderBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Cti Code
     *
     * @return bit 5 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7CtiCode() {
        return ((newOrderBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Manual Order Indicator
     *
     * @return bit 6 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7ManualOrderIndicator() {
        return ((newOrderBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Operator Id
     *
     * @return bit 7 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7OperatorId() {
        return ((newOrderBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield7() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield8() {
        return numberOfNewOrderBitfields() >= 8L;
    }

    /**
     * BitSet NewOrder byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield8()} says it is not on the wire
     */
    public byte newOrderBitfield8() {
        if (!hasNewOrderBitfield8()) {
            throw new IllegalStateException("New Order Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield8());
    }

    /**
     * New Order Bitfield 8 Reserved 1
     *
     * @return bit 0 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved1() {
        return (newOrderBitfield8() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved2() {
        return ((newOrderBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Clearing Optional Data
     *
     * @return bit 2 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8ClearingOptionalData() {
        return ((newOrderBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Client Id Attr
     *
     * @return bit 3 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8ClientIdAttr() {
        return ((newOrderBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Frequent Trader Id
     *
     * @return bit 4 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8FrequentTraderId() {
        return ((newOrderBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Compression
     *
     * @return bit 5 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Compression() {
        return ((newOrderBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Floor Destination
     *
     * @return bit 6 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8FloorDestination() {
        return ((newOrderBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Floor Routing Inst
     *
     * @return bit 7 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8FloorRoutingInst() {
        return ((newOrderBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield8() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield9() {
        return numberOfNewOrderBitfields() >= 9L;
    }

    /**
     * BitSet NewOrder byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield9()} says it is not on the wire
     */
    public byte newOrderBitfield9() {
        if (!hasNewOrderBitfield9()) {
            throw new IllegalStateException("New Order Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield9());
    }

    /**
     * New Order Bitfield 9 Order Origin
     *
     * @return bit 0 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9OrderOrigin() {
        return (newOrderBitfield9() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Ors
     *
     * @return bit 1 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9Ors() {
        return ((newOrderBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Price Type
     *
     * @return bit 2 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9PriceType() {
        return ((newOrderBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9Reserved8() {
        return ((newOrderBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9Reserved16() {
        return ((newOrderBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9Reserved32() {
        return ((newOrderBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Cross Trade Flag
     *
     * @return bit 6 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9CrossTradeFlag() {
        return ((newOrderBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 9 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield9()}
     */
    public boolean newOrderBitfield9NewOrderBitfield9Reserved128() {
        return ((newOrderBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield9() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield10() {
        return numberOfNewOrderBitfields() >= 10L;
    }

    /**
     * BitSet NewOrder byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield10()} says it is not on the wire
     */
    public byte newOrderBitfield10() {
        if (!hasNewOrderBitfield10()) {
            throw new IllegalStateException("New Order Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield10());
    }

    /**
     * New Order Bitfield 10 Held
     *
     * @return bit 0 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Held() {
        return (newOrderBitfield10() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Locate Broker
     *
     * @return bit 1 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10LocateBroker() {
        return ((newOrderBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved4() {
        return ((newOrderBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved8() {
        return ((newOrderBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved16() {
        return ((newOrderBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved32() {
        return ((newOrderBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved64() {
        return ((newOrderBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 10 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield10()}
     */
    public boolean newOrderBitfield10NewOrderBitfield10Reserved128() {
        return ((newOrderBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield10() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #newOrderBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasNewOrderBitfield11() {
        return numberOfNewOrderBitfields() >= 11L;
    }

    /**
     * BitSet NewOrder byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasNewOrderBitfield11()} says it is not on the wire
     */
    public byte newOrderBitfield11() {
        if (!hasNewOrderBitfield11()) {
            throw new IllegalStateException("New Order Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfNewOrderBitfield11());
    }

    /**
     * New Order Bitfield 11 Reserved 1
     *
     * @return bit 0 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved1() {
        return (newOrderBitfield11() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved2() {
        return ((newOrderBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved4() {
        return ((newOrderBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved8() {
        return ((newOrderBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved16() {
        return ((newOrderBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved32() {
        return ((newOrderBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved64() {
        return ((newOrderBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 11 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield11()}
     */
    public boolean newOrderBitfield11NewOrderBitfield11Reserved128() {
        return ((newOrderBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield11() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1ClearingFirm());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1ClearingAccount());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1Price());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1ExecInst());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1OrdType());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1TimeInForce());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1MinQty());
    }

    /**
     * Min Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMinQty()} says it is not on the wire
     */
    public long minQty() {
        if (!hasMinQty()) {
            throw new IllegalStateException("Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMinQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQty() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1MaxFloor());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfNewOrderBitfields() >= 2L) && (hasNewOrderBitfield2() && newOrderBitfield2NewOrderBitfield2Symbol());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfNewOrderBitfields() >= 2L) && (hasNewOrderBitfield2() && newOrderBitfield2NewOrderBitfield2Capacity());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfNewOrderBitfields() >= 2L) && (hasNewOrderBitfield2() && newOrderBitfield2NewOrderBitfield2RoutingInst());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfNewOrderBitfields() >= 3L) && (hasNewOrderBitfield3() && newOrderBitfield3NewOrderBitfield3Account());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfNewOrderBitfields() >= 3L) && (hasNewOrderBitfield3() && newOrderBitfield3NewOrderBitfield3DisplayIndicator());
    }

    /**
     * Display Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Display Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public char displayIndicatorRaw() {
        if (!hasDisplayIndicator()) {
            throw new IllegalStateException("Display Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDisplayIndicator()) & 0xFF);
    }

    private int offsetOfDisplayIndicator() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfNewOrderBitfields() >= 3L) && (hasNewOrderBitfield3() && newOrderBitfield3NewOrderBitfield3PreventMatch());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfNewOrderBitfields() >= 3L) && (hasNewOrderBitfield3() && newOrderBitfield3NewOrderBitfield3ExpireTime());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4MaturityDate());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4StrikePrice());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4PutOrCall());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #riskReset()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRiskReset() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4RiskReset());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4CmtaNumber());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfNewOrderBitfields() >= 4L) && (hasNewOrderBitfield4() && newOrderBitfield4NewOrderBitfield4TargetPartyId());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfNewOrderBitfields() >= 5L) && (hasNewOrderBitfield5() && newOrderBitfield5NewOrderBitfield5SessionEligibility());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfNewOrderBitfields() >= 5L) && (hasNewOrderBitfield5() && newOrderBitfield5NewOrderBitfield5AttributedQuote());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #displayRange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayRange() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6DisplayRange());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6StopPx());
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasStopPx()} says it is not on the wire
     */
    public long stopPx() {
        if (!hasStopPx()) {
            throw new IllegalStateException("Stop Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStopPx());
    }

    private int offsetOfStopPx() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6RoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public TextView routStrategy() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return routStrategyView.wrap(buffer, offset + offsetOfRoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public long routStrategyRaw() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfRoutStrategy());
    }

    private int offsetOfRoutStrategy() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6RouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public TextView routeDeliveryMethod() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return routeDeliveryMethodView.wrap(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public long routeDeliveryMethodRaw() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    private int offsetOfRouteDeliveryMethod() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6ExDestination());
    }

    /**
     * Ex Destination
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Ex Destination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public char exDestinationRaw() {
        if (!hasExDestination()) {
            throw new IllegalStateException("Ex Destination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExDestination()) & 0xFF);
    }

    private int offsetOfExDestination() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6EchoText());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6AuctionId());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfNewOrderBitfields() >= 6L) && (hasNewOrderBitfield6() && newOrderBitfield6NewOrderBitfield6RoutingFirmId());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #customGroupId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustomGroupId() {
        return (numberOfNewOrderBitfields() >= 7L) && (hasNewOrderBitfield7() && newOrderBitfield7NewOrderBitfield7CustomGroupId());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8ClearingOptionalData());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8ClientIdAttr());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8FrequentTraderId());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8Compression());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8FloorDestination());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfNewOrderBitfields() >= 8L) && (hasNewOrderBitfield8() && newOrderBitfield8NewOrderBitfield8FloorRoutingInst());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfNewOrderBitfields() >= 9L) && (hasNewOrderBitfield9() && newOrderBitfield9NewOrderBitfield9OrderOrigin());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ors()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrs() {
        return (numberOfNewOrderBitfields() >= 9L) && (hasNewOrderBitfield9() && newOrderBitfield9NewOrderBitfield9Ors());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfNewOrderBitfields() >= 9L) && (hasNewOrderBitfield9() && newOrderBitfield9NewOrderBitfield9PriceType());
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfNewOrderBitfields() >= 10L) && (hasNewOrderBitfield10() && newOrderBitfield10NewOrderBitfield10Held());
    }

    /**
     * Held
     *
     * @return the value, or null when the protocol declares none for {@link #heldRaw()}
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public Held held() {
        return Held.get(heldRaw());
    }

    /**
     * Held
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public char heldRaw() {
        if (!hasHeld()) {
            throw new IllegalStateException("Held is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfHeld()) & 0xFF);
    }

    private int offsetOfHeld() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasNewOrderBitfield9() ? 1 : 0) + (hasNewOrderBitfield10() ? 1 : 0) + (hasNewOrderBitfield11() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasMaxFloor() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAccount() ? 16 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasDisplayRange() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasAuctionId() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasOrs() ? 1 : 0) + (hasPriceType() ? 1 : 0);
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
        builder.append(", numberOfNewOrderBitfields=").append(numberOfNewOrderBitfields());
        if (hasNewOrderBitfield1()) {
            builder.append(", newOrderBitfield1=").append(newOrderBitfield1());
        }
        if (hasNewOrderBitfield2()) {
            builder.append(", newOrderBitfield2=").append(newOrderBitfield2());
        }
        if (hasNewOrderBitfield3()) {
            builder.append(", newOrderBitfield3=").append(newOrderBitfield3());
        }
        if (hasNewOrderBitfield4()) {
            builder.append(", newOrderBitfield4=").append(newOrderBitfield4());
        }
        if (hasNewOrderBitfield5()) {
            builder.append(", newOrderBitfield5=").append(newOrderBitfield5());
        }
        if (hasNewOrderBitfield6()) {
            builder.append(", newOrderBitfield6=").append(newOrderBitfield6());
        }
        if (hasNewOrderBitfield7()) {
            builder.append(", newOrderBitfield7=").append(newOrderBitfield7());
        }
        if (hasNewOrderBitfield8()) {
            builder.append(", newOrderBitfield8=").append(newOrderBitfield8());
        }
        if (hasNewOrderBitfield9()) {
            builder.append(", newOrderBitfield9=").append(newOrderBitfield9());
        }
        if (hasNewOrderBitfield10()) {
            builder.append(", newOrderBitfield10=").append(newOrderBitfield10());
        }
        if (hasNewOrderBitfield11()) {
            builder.append(", newOrderBitfield11=").append(newOrderBitfield11());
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
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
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
        if (hasMinQty()) {
            builder.append(", minQty=").append(minQty());
        }
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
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
        if (hasDisplayIndicator()) {
            DisplayIndicator displayIndicator = displayIndicator();
            if (displayIndicator == null) {
                builder.append(", displayIndicator=").append(displayIndicatorRaw());
            }
            else {
                builder.append(", displayIndicator=").append(displayIndicator.name());
            }
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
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
        if (hasRiskReset()) {
            builder.append(", riskReset=").append(riskReset());
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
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
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
            }
        }
        if (hasDisplayRange()) {
            builder.append(", displayRange=").append(displayRange());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutStrategy()) {
            builder.append(", routStrategy=").append(routStrategy());
        }
        if (hasRouteDeliveryMethod()) {
            builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        }
        if (hasExDestination()) {
            ExDestination exDestination = exDestination();
            if (exDestination == null) {
                builder.append(", exDestination=").append(exDestinationRaw());
            }
            else {
                builder.append(", exDestination=").append(exDestination.name());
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
        if (hasCustomGroupId()) {
            builder.append(", customGroupId=").append(customGroupId());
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
        if (hasCompression()) {
            Compression compression = compression();
            if (compression == null) {
                builder.append(", compression=").append(compressionRaw());
            }
            else {
                builder.append(", compression=").append(compression.name());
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
        if (hasHeld()) {
            Held held = held();
            if (held == null) {
                builder.append(", held=").append(heldRaw());
            }
            else {
                builder.append(", held=").append(held.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
