package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CancelOrigOnReject;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrdType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the ModifyOrderV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Modify Order V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order V 2 Message";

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
     * Where {@link #numberOfModifyOrderV2Bitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MODIFY_ORDER_V2_BITFIELDS_OFFSET = 40;

    /**
     * Where {@link #modifyOrderV2Bitfield1()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_V2_BITFIELD_1_OFFSET = 41;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderV2Message() {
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
        if (hasModifyOrderV2Bitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasModifyOrderV2Bitfield2()) {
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
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustOrderHandlingInst()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders. However, we strongly recommend that you keep your ClOrdID values at least day- unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfModifyOrderV2Bitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_MODIFY_ORDER_V2_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #modifyOrderV2Bitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderV2Bitfield1() {
        return numberOfModifyOrderV2Bitfields() >= 1L;
    }

    /**
     * BitSet ModifyOrderV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyOrderV2Bitfield1()} says it is not on the wire
     */
    public byte modifyOrderV2Bitfield1() {
        if (!hasModifyOrderV2Bitfield1()) {
            throw new IllegalStateException("Modify Order V 2 Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + MODIFY_ORDER_V2_BITFIELD_1_OFFSET);
    }

    /**
     * Modify Order V 2 Bitfield 1 Clearing Firm
     *
     * @return bit 0 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1ClearingFirm() {
        return (modifyOrderV2Bitfield1() & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Expire Time
     *
     * @return bit 1 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1ExpireTime() {
        return ((modifyOrderV2Bitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Order Qty
     *
     * @return bit 2 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1OrderQty() {
        return ((modifyOrderV2Bitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Price
     *
     * @return bit 3 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1Price() {
        return ((modifyOrderV2Bitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1OrdType() {
        return ((modifyOrderV2Bitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Cancel Orig On Reject
     *
     * @return bit 5 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1CancelOrigOnReject() {
        return ((modifyOrderV2Bitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Exec Inst
     *
     * @return bit 6 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1ExecInst() {
        return ((modifyOrderV2Bitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 1 Side
     *
     * @return bit 7 of {@link #modifyOrderV2Bitfield1()}
     */
    public boolean modifyOrderV2Bitfield1ModifyOrderV2Bitfield1Side() {
        return ((modifyOrderV2Bitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #modifyOrderV2Bitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasModifyOrderV2Bitfield2() {
        return numberOfModifyOrderV2Bitfields() >= 2L;
    }

    /**
     * BitSet ModifyOrderV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasModifyOrderV2Bitfield2()} says it is not on the wire
     */
    public byte modifyOrderV2Bitfield2() {
        if (!hasModifyOrderV2Bitfield2()) {
            throw new IllegalStateException("Modify Order V 2 Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfModifyOrderV2Bitfield2());
    }

    /**
     * Modify Order V 2 Bitfield 2 Max Floor
     *
     * @return bit 0 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2MaxFloor() {
        return (modifyOrderV2Bitfield2() & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Stop Px
     *
     * @return bit 1 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2StopPx() {
        return ((modifyOrderV2Bitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Routing Firm Id
     *
     * @return bit 2 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2RoutingFirmId() {
        return ((modifyOrderV2Bitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Manual Order Indicator
     *
     * @return bit 3 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2ManualOrderIndicator() {
        return ((modifyOrderV2Bitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Operator Id
     *
     * @return bit 4 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2OperatorId() {
        return ((modifyOrderV2Bitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Frequent Trader Id
     *
     * @return bit 5 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2FrequentTraderId() {
        return ((modifyOrderV2Bitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Cust Order Handling Inst
     *
     * @return bit 6 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2CustOrderHandlingInst() {
        return ((modifyOrderV2Bitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Modify Order V 2 Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #modifyOrderV2Bitfield2()}
     */
    public boolean modifyOrderV2Bitfield2ModifyOrderV2Bitfield2Reserved() {
        return ((modifyOrderV2Bitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfModifyOrderV2Bitfield2() {
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfModifyOrderV2Bitfields() >= 1L) && (hasModifyOrderV2Bitfield1() && modifyOrderV2Bitfield1ModifyOrderV2Bitfield1ClearingFirm());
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
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0) + (hasModifyOrderV2Bitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfModifyOrderV2Bitfields() >= 1L) && (hasModifyOrderV2Bitfield1() && modifyOrderV2Bitfield1ModifyOrderV2Bitfield1OrdType());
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
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0) + (hasModifyOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cancelOrigOnReject()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCancelOrigOnReject() {
        return (numberOfModifyOrderV2Bitfields() >= 1L) && (hasModifyOrderV2Bitfield1() && modifyOrderV2Bitfield1ModifyOrderV2Bitfield1CancelOrigOnReject());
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
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0) + (hasModifyOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfModifyOrderV2Bitfields() >= 2L) && (hasModifyOrderV2Bitfield2() && modifyOrderV2Bitfield2ModifyOrderV2Bitfield2StopPx());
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
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0) + (hasModifyOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfModifyOrderV2Bitfields() >= 2L) && (hasModifyOrderV2Bitfield2() && modifyOrderV2Bitfield2ModifyOrderV2Bitfield2CustOrderHandlingInst());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public char custOrderHandlingInstRaw() {
        if (!hasCustOrderHandlingInst()) {
            throw new IllegalStateException("Cust Order Handling Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCustOrderHandlingInst()) & 0xFF);
    }

    private int offsetOfCustOrderHandlingInst() {
        return 41 + (hasModifyOrderV2Bitfield1() ? 1 : 0) + (hasModifyOrderV2Bitfield2() ? 1 : 0) + (hasClearingFirm() ? 4 : 0) + (hasOrdType() ? 1 : 0) + (hasCancelOrigOnReject() ? 1 : 0) + (hasStopPx() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(clOrdId());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", numberOfModifyOrderV2Bitfields=").append(numberOfModifyOrderV2Bitfields());
        if (hasModifyOrderV2Bitfield1()) {
            builder.append(", modifyOrderV2Bitfield1=").append(modifyOrderV2Bitfield1());
        }
        if (hasModifyOrderV2Bitfield2()) {
            builder.append(", modifyOrderV2Bitfield2=").append(modifyOrderV2Bitfield2());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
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
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasCustOrderHandlingInst()) {
            CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
            if (custOrderHandlingInst == null) {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
            }
            else {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
