package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.BulletinType;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums.ContinueMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.types.TextView;

/**
 * Represents the BulletinsMessage message from the SolaMulticast protocol.
 *
 * <p>
 * When a Trading instrument has been halted by BOX, a Bulletin Message explaining the reason for the halt will be transmitted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulletinsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulletins Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #bulletinType()} starts, from the message's start.
     */
    public static final int BULLETIN_TYPE_OFFSET = 1;

    /**
     * Where {@link #bulletinContents()} starts, from the message's start.
     */
    public static final int BULLETIN_CONTENTS_OFFSET = 2;

    /**
     * Where {@link #continueMarker()} starts, from the message's start.
     */
    public static final int CONTINUE_MARKER_OFFSET = 81;

    private final TextView bulletinContentsView = new TextView(79, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulletinsMessage() {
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
     * Bulletin Type
     *
     * @return the value, or null when the protocol declares none for {@link #bulletinTypeRaw()}
     */
    public BulletinType bulletinType() {
        return BulletinType.get(bulletinTypeRaw());
    }

    /**
     * Bulletin Type
     *
     * @return the value as it was sent
     */
    public char bulletinTypeRaw() {
        return (char) (buffer.getByte(offset + BULLETIN_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Bulletin in textual format. Left justified and blank filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bulletinContents() {
        return bulletinContentsView.wrap(buffer, offset + BULLETIN_CONTENTS_OFFSET);
    }

    /**
     * Continue Marker
     *
     * @return the value, or null when the protocol declares none for {@link #continueMarkerRaw()}
     */
    public ContinueMarker continueMarker() {
        return ContinueMarker.get(continueMarkerRaw());
    }

    /**
     * Continue Marker
     *
     * @return the value as it was sent
     */
    public char continueMarkerRaw() {
        return (char) (buffer.getByte(offset + CONTINUE_MARKER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        BulletinType bulletinType = bulletinType();
        if (bulletinType == null) {
            builder.append("bulletinType=").append(bulletinTypeRaw());
        }
        else {
            builder.append("bulletinType=").append(bulletinType.name());
        }
        builder.append(", bulletinContents=").append(bulletinContents());
        ContinueMarker continueMarker = continueMarker();
        if (continueMarker == null) {
            builder.append(", continueMarker=").append(continueMarkerRaw());
        }
        else {
            builder.append(", continueMarker=").append(continueMarker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
