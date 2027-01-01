package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.Vendor;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.TextView;

/**
 * Represents the VendorMappingMessage message from the ArcaBook protocol.
 *
 * <p>
 * This message will be sent to inform the subscribers of other vendor symbology that maps to NYSE Symbols
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VendorMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vendor Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #vendorId()} starts, from the message's start.
     */
    public static final int VENDOR_ID_OFFSET = 4;

    /**
     * Where {@link #vendorId2()} starts, from the message's start.
     */
    public static final int VENDOR_ID_2_OFFSET = 12;

    /**
     * Where {@link #vendor()} starts, from the message's start.
     */
    public static final int VENDOR_OFFSET = 32;

    private final TextView vendorId2View = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VendorMappingMessage() {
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
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Vendor Mapping Table below
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long vendorId() {
        return Codec.getLongLE(buffer, offset + VENDOR_ID_OFFSET);
    }

    /**
     * See Vendor Mapping Table below
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView vendorId2() {
        return vendorId2View.wrap(buffer, offset + VENDOR_ID_2_OFFSET);
    }

    /**
     * This field identifies which vendor this mapping applies to:
     *
     * @return the value, or null when the protocol declares none for {@link #vendorRaw()}
     */
    public Vendor vendor() {
        return Vendor.get(vendorRaw());
    }

    /**
     * This field identifies which vendor this mapping applies to:
     *
     * @return the value as it was sent
     */
    public short vendorRaw() {
        return (short) (buffer.getByte(offset + VENDOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", vendorId=").append(Long.toUnsignedString(vendorId()));
        builder.append(", vendorId2=").append(vendorId2());
        Vendor vendor = vendor();
        if (vendor == null) {
            builder.append(", vendor=").append(vendorRaw());
        }
        else {
            builder.append(", vendor=").append(vendor.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
