package omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.messages.application;

import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.enums.CancelOrigOnReject;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.enums.ExecInst;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.enums.OrdType;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.types.Flyweight;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.types.Message;
import omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.types.TextView;

/**
 * Represents the ModifyOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to modify an order. T.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 41;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #numberOfModifyOrderBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MODIFY_ORDER_BITFIELDS_OFFSET = 40;

    /**
     * Where {@link #modifyOrderBitfield1()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_BITFIELD_1_OFFSET = 41;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
        if (hasModifyOrderBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyOrderBitfield2()) {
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
        if (hasOrderQtyLong()) {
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
        if (hasCancelOrigOnReject()) {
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
        if (hasMaxFloor()) {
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
        if (hasRoutingFirmId()) {
            length += 4;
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
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel. For mass cancel requests, must be empty (all zeroes).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended to the message.
     *
     * @return the value
     */
    public short numberOfModifyOrderBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_MODIFY_ORDER_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #modifyOrderBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderBitfield1() {
        return numberOfModifyOrderBitfields() >= 1L;
    }

    /**
     * BitSet ModifyOrder byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyOrderBitfield1()} says it is not on the wire
     */
    public byte modifyOrderBitfield1() {
        if (!hasModifyOrderBitfield1()) {
            throw new IllegalStateException("Modify Order Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + MODIFY_ORDER_BITFIELD_1_OFFSET);
    }

    /**
     * Modify Order Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1ClearingFirm() {
        return (modifyOrderBitfield1() & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Reserved
     *
     * @return bit 1 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1Reserved() {
        return ((modifyOrderBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Order Qty
     *
     * @return bit 2 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1OrderQty() {
        return ((modifyOrderBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Price
     *
     * @return bit 3 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1Price() {
        return ((modifyOrderBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1OrdType() {
        return ((modifyOrderBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Cancel Orig On Reject
     *
     * @return bit 5 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1CancelOrigOnReject() {
        return ((modifyOrderBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Exec Inst
     *
     * @return bit 6 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1ExecInst() {
        return ((modifyOrderBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 1 Side
     *
     * @return bit 7 of {@link #modifyOrderBitfield1()}
     */
    public boolean modifyOrderBitfield1ModifyOrderBitfield1Side() {
        return ((modifyOrderBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #modifyOrderBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderBitfield2() {
        return numberOfModifyOrderBitfields() >= 2L;
    }

    /**
     * BitSet ModifyOrder byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyOrderBitfield2()} says it is not on the wire
     */
    public byte modifyOrderBitfield2() {
        if (!hasModifyOrderBitfield2()) {
            throw new IllegalStateException("Modify Order Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfModifyOrderBitfield2());
    }

    /**
     * Modify Order Bitfield 2 Max Floor
     *
     * @return bit 0 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2MaxFloor() {
        return (modifyOrderBitfield2() & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Stop Px
     *
     * @return bit 1 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2StopPx() {
        return ((modifyOrderBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Routing Firm Id
     *
     * @return bit 2 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2RoutingFirmId() {
        return ((modifyOrderBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Reserved 8
     *
     * @return bit 3 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2Reserved8() {
        return ((modifyOrderBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Reserved 16
     *
     * @return bit 4 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2Reserved16() {
        return ((modifyOrderBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Frequent Trader Id
     *
     * @return bit 5 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2FrequentTraderId() {
        return ((modifyOrderBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Reserved 64
     *
     * @return bit 6 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2Reserved64() {
        return ((modifyOrderBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Modify Order Bitfield 2 Reserved 128
     *
     * @return bit 7 of {@link #modifyOrderBitfield2()}
     */
    public boolean modifyOrderBitfield2ModifyOrderBitfield2Reserved128() {
        return ((modifyOrderBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfModifyOrderBitfield2() {
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1ClearingFirm());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1OrderQty());
    }

    /**
     * Order quantity. System limit is 999,999 shares.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQtyLong()} says it is not on the wire
     */
    public long orderQtyLong() {
        if (!hasOrderQtyLong()) {
            throw new IllegalStateException("Order Qty Long is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQtyLong()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQtyLong() {
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1Price());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1OrdType());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #cancelOrigOnReject()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrigOnReject() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1CancelOrigOnReject());
    }

    /**
     * Cancel Orig On Reject
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOrigOnRejectRaw()}
     * @throws IllegalStateException when {@link #hasCancelOrigOnReject()} says it is not on the wire
     */
    public CancelOrigOnReject cancelOrigOnReject() {
        return CancelOrigOnReject.get(cancelOrigOnRejectRaw());
    }

    /**
     * Cancel Orig On Reject
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCancelOrigOnReject()} says it is not on the wire
     */
    public char cancelOrigOnRejectRaw() {
        if (!hasCancelOrigOnReject()) {
            throw new IllegalStateException("Cancel Orig On Reject is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCancelOrigOnReject()) & 0xFF);
    }

    private int offsetOfCancelOrigOnReject() {
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfModifyOrderBitfields() >= 1L) && (hasModifyOrderBitfield1() && modifyOrderBitfield1ModifyOrderBitfield1ExecInst());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfModifyOrderBitfields() >= 2L) && (hasModifyOrderBitfield2() && modifyOrderBitfield2ModifyOrderBitfield2MaxFloor());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfModifyOrderBitfields() >= 2L) && (hasModifyOrderBitfield2() && modifyOrderBitfield2ModifyOrderBitfield2StopPx());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfModifyOrderBitfields() >= 2L) && (hasModifyOrderBitfield2() && modifyOrderBitfield2ModifyOrderBitfield2RoutingFirmId());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfModifyOrderBitfields() >= 2L) && (hasModifyOrderBitfield2() && modifyOrderBitfield2ModifyOrderBitfield2FrequentTraderId());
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
        return 41 + (hasModifyOrderBitfield1() ? 1 : 0) + (hasModifyOrderBitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPriceLong() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0) + (hasExecInst() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", numberOfModifyOrderBitfields=").append(numberOfModifyOrderBitfields());
        if (hasModifyOrderBitfield1()) {
            builder.append(", modifyOrderBitfield1=").append(modifyOrderBitfield1());
        }
        if (hasModifyOrderBitfield2()) {
            builder.append(", modifyOrderBitfield2=").append(modifyOrderBitfield2());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasOrderQtyLong()) {
            builder.append(", orderQtyLong=").append(orderQtyLong());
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
        if (hasCancelOrigOnReject()) {
            CancelOrigOnReject cancelOrigOnReject = cancelOrigOnReject();
            if (cancelOrigOnReject == null) {
                builder.append(", cancelOrigOnReject=").append(cancelOrigOnRejectRaw());
            }
            else {
                builder.append(", cancelOrigOnReject=").append(cancelOrigOnReject.name());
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
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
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
