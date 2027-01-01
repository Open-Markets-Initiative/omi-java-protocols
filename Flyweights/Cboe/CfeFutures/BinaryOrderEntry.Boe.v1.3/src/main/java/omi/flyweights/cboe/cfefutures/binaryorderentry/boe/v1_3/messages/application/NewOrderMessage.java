package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.OrdType;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.TimeInForce;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.TextView;

/**
 * Represents the NewOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A new order message consists of a number of required fields followed by a number of optional fields.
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
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 21;

    /**
     * Where {@link #numberOfNewOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_NEW_ORDER_BITFIELDS_OFFSET = 25;

    /**
     * Where {@link #newOrderBitfield1()} starts, from the message's start.
     */
    public static final int NEW_ORDER_BITFIELD_1_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView riskResetView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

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
        if (hasPrice()) {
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
        if (hasMinQty()) {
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
        if (hasMaturityDate()) {
            length += 4;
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
        if (hasStopPx()) {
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
        if (hasCtiCode()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasManualOrderIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOeoid()) {
            length += 18;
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
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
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
     * New Order Bitfield 1 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1Reserved8() {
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
     * New Order Bitfield 1 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield1()}
     */
    public boolean newOrderBitfield1NewOrderBitfield1Reserved128() {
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
     * New Order Bitfield 2 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved2() {
        return ((newOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved4() {
        return ((newOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved8() {
        return ((newOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved16() {
        return ((newOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 2 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved32() {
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
     * New Order Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield2()}
     */
    public boolean newOrderBitfield2NewOrderBitfield2Reserved128() {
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
     * New Order Bitfield 3 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved2() {
        return ((newOrderBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved4() {
        return ((newOrderBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved8() {
        return ((newOrderBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 3 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved16() {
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
     * New Order Bitfield 3 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield3()}
     */
    public boolean newOrderBitfield3NewOrderBitfield3Reserved64() {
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
     * New Order Bitfield 4 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4Reserved2() {
        return ((newOrderBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4Reserved4() {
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
     * New Order Bitfield 4 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4Reserved64() {
        return ((newOrderBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 4 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield4()}
     */
    public boolean newOrderBitfield4NewOrderBitfield4Reserved128() {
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
     * New Order Bitfield 5 Reserved 1
     *
     * @return bit 0 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved1() {
        return (newOrderBitfield5() & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 2
     *
     * @return bit 1 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved2() {
        return ((newOrderBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved4() {
        return ((newOrderBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved8() {
        return ((newOrderBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved16() {
        return ((newOrderBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved32() {
        return ((newOrderBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved64() {
        return ((newOrderBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 5 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield5()}
     */
    public boolean newOrderBitfield5NewOrderBitfield5Reserved128() {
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
     * New Order Bitfield 6 Reserved 1
     *
     * @return bit 0 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved1() {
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
     * New Order Bitfield 6 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved4() {
        return ((newOrderBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved8() {
        return ((newOrderBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved16() {
        return ((newOrderBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved32() {
        return ((newOrderBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved64() {
        return ((newOrderBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 6 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield6()}
     */
    public boolean newOrderBitfield6NewOrderBitfield6Reserved128() {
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
     * New Order Bitfield 7 Reserved 1
     *
     * @return bit 0 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7Reserved1() {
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
     * New Order Bitfield 7 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7Reserved4() {
        return ((newOrderBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7Reserved8() {
        return ((newOrderBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 7 Reserved 16
     *
     * @return bit 4 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7Reserved16() {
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
     * New Order Bitfield 7 Oeoid
     *
     * @return bit 7 of {@link #newOrderBitfield7()}
     */
    public boolean newOrderBitfield7NewOrderBitfield7Oeoid() {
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
     * New Order Bitfield 8 Si Indicator
     *
     * @return bit 1 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8SiIndicator() {
        return ((newOrderBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Reserved 4
     *
     * @return bit 2 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved4() {
        return ((newOrderBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Reserved 8
     *
     * @return bit 3 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved8() {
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
     * New Order Bitfield 8 Reserved 32
     *
     * @return bit 5 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved32() {
        return ((newOrderBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Reserved 64
     *
     * @return bit 6 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved64() {
        return ((newOrderBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * New Order Bitfield 8 Reserved 128
     *
     * @return bit 7 of {@link #newOrderBitfield8()}
     */
    public boolean newOrderBitfield8NewOrderBitfield8Reserved128() {
        return ((newOrderBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfNewOrderBitfield8() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfNewOrderBitfields() >= 1L) && (hasNewOrderBitfield1() && newOrderBitfield1NewOrderBitfield1Price());
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasPrice()} says it is not on the wire
     */
    public long price() {
        if (!hasPrice()) {
            throw new IllegalStateException("Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPrice());
    }

    private int offsetOfPrice() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ctiCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCtiCode() {
        return (numberOfNewOrderBitfields() >= 7L) && (hasNewOrderBitfield7() && newOrderBitfield7NewOrderBitfield7CtiCode());
    }

    /**
     * Cti Code
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     * @throws IllegalStateException when {@link #hasCtiCode()} says it is not on the wire
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * Cti Code
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCtiCode()} says it is not on the wire
     */
    public char ctiCodeRaw() {
        if (!hasCtiCode()) {
            throw new IllegalStateException("Cti Code is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCtiCode()) & 0xFF);
    }

    private int offsetOfCtiCode() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0);
    }

    /**
     * Gets whether {@link #manualOrderIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasManualOrderIndicator() {
        return (numberOfNewOrderBitfields() >= 7L) && (hasNewOrderBitfield7() && newOrderBitfield7NewOrderBitfield7ManualOrderIndicator());
    }

    /**
     * Manual Order Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasManualOrderIndicator()} says it is not on the wire
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Manual Order Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasManualOrderIndicator()} says it is not on the wire
     */
    public char manualOrderIndicatorRaw() {
        if (!hasManualOrderIndicator()) {
            throw new IllegalStateException("Manual Order Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfManualOrderIndicator()) & 0xFF);
    }

    private int offsetOfManualOrderIndicator() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasCtiCode() ? 1 : 0);
    }

    /**
     * Gets whether {@link #oeoid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOeoid() {
        return (numberOfNewOrderBitfields() >= 7L) && (hasNewOrderBitfield7() && newOrderBitfield7NewOrderBitfield7Oeoid());
    }

    /**
     * Oeoid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOeoid()} says it is not on the wire
     */
    public TextView oeoid() {
        if (!hasOeoid()) {
            throw new IllegalStateException("Oeoid is not on the wire");
        }
        return oeoidView.wrap(buffer, offset + offsetOfOeoid());
    }

    private int offsetOfOeoid() {
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0);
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
        return 26 + (hasNewOrderBitfield1() ? 1 : 0) + (hasNewOrderBitfield2() ? 1 : 0) + (hasNewOrderBitfield3() ? 1 : 0) + (hasNewOrderBitfield4() ? 1 : 0) + (hasNewOrderBitfield5() ? 1 : 0) + (hasNewOrderBitfield6() ? 1 : 0) + (hasNewOrderBitfield7() ? 1 : 0) + (hasNewOrderBitfield8() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasPreventMatch() ? 3 : 0) + (hasExpireTime() ? 8 : 0) + (hasMaturityDate() ? 4 : 0) + (hasRiskReset() ? 8 : 0) + (hasOpenClose() ? 1 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasCustomGroupId() ? 2 : 0) + (hasCtiCode() ? 1 : 0) + (hasManualOrderIndicator() ? 1 : 0) + (hasOeoid() ? 18 : 0);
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
        builder.append(", orderQty=").append(orderQty());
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
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasPrice()) {
            builder.append(", price=").append(price());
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
        if (hasAccount()) {
            builder.append(", account=").append(account());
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
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasCustomGroupId()) {
            builder.append(", customGroupId=").append(customGroupId());
        }
        if (hasCtiCode()) {
            CtiCode ctiCode = ctiCode();
            if (ctiCode == null) {
                builder.append(", ctiCode=").append(ctiCodeRaw());
            }
            else {
                builder.append(", ctiCode=").append(ctiCode.name());
            }
        }
        if (hasManualOrderIndicator()) {
            ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
            if (manualOrderIndicator == null) {
                builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
            }
            else {
                builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
            }
        }
        if (hasOeoid()) {
            builder.append(", oeoid=").append(oeoid());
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
