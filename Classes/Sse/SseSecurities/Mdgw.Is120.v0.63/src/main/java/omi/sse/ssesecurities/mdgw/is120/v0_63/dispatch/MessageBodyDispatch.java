package omi.sse.ssesecurities.mdgw.is120.v0_63.dispatch;

import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.application.MarketDataSnapshotMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.application.MarketStatusMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.application.TickbytickMarketDataMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.public_.ChannelHeartbeat;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.public_.RetransmissionMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.session.HeartbeatMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.session.LogonMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.messages.session.LogoutMessage;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Message;

/**
 * Selects the message a Message Body branch holds by its MsgType.
 */
public final class MessageBodyDispatch {

    private MessageBodyDispatch() {
    }

    /**
     * Decodes the message a MsgType selects.
     *
     * @param msgtype the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String msgtype, byte[] data, int offset, int end) {
        Message message;
        if ("S001".equals(msgtype)) {
            message = new LogonMessage();
        } else if ("S002".equals(msgtype)) {
            message = new LogoutMessage();
        } else if ("S003".equals(msgtype)) {
            message = new HeartbeatMessage();
        } else if ("P001".equals(msgtype)) {
            message = new ChannelHeartbeat();
        } else if ("P002".equals(msgtype)) {
            message = new RetransmissionMessage();
        } else if ("M101".equals(msgtype)) {
            message = new MarketStatusMessage();
        } else if ("M102".equals(msgtype)) {
            message = new MarketDataSnapshotMessage();
        } else if ("M201".equals(msgtype)) {
            message = new TickbytickMarketDataMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
